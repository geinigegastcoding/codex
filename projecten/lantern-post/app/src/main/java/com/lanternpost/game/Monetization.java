package com.lanternpost.game;

import android.app.Activity;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.text.TextUtils;

import androidx.annotation.NonNull;

import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;

import java.util.Collections;
import java.util.List;

/** Play Billing, consent-gated ads, and cached ad-free entitlement for one Activity. */
public final class Monetization {
    private static final String PRODUCT_REMOVE_ADS = "remove_ads";
    private static final String PREFS = "lantern_post_monetization";
    private static final String PREF_AD_FREE = "ad_free_owned";
    private static final String PREF_LAST_AD_TIME = "last_interstitial_time";
    private static final long AD_COOLDOWN_MS = 3 * 60 * 1000L;
    private static final String TEST_INTERSTITIAL_ID = "ca-app-pub-3940256099942544/1033173712";

    private final Activity activity;
    private final Runnable changed;
    private final android.content.SharedPreferences preferences;
    private final ConsentInformation consentInformation;
    private final BillingClient billingClient;

    private boolean destroyed;
    private boolean billingReady;
    private boolean billingConnecting;
    private boolean mobileAdsInitializing;
    private boolean mobileAdsReady;
    private boolean consentUpdateComplete;
    private boolean consentCheckpointHandled;
    private boolean consentFlowCompleted;
    private boolean adFree;
    private boolean adLoadInProgress;
    private long ownershipQueryGeneration;
    private long purchaseEventGeneration;
    private InterstitialAd interstitialAd;
    private ProductDetails productDetails;
    private String priceText = "Price unavailable";
    private String status = "Monetization is starting.";
    private Runnable pendingContinue;

    public Monetization(@NonNull Activity activity, @NonNull Runnable changed) {
        this.activity = activity;
        this.changed = changed;
        this.preferences = activity.getSharedPreferences(PREFS, Activity.MODE_PRIVATE);
        this.adFree = preferences.getBoolean(PREF_AD_FREE, false);
        this.consentInformation = UserMessagingPlatform.getConsentInformation(activity);
        PurchasesUpdatedListener purchasesUpdatedListener = this::onPurchasesUpdated;
        this.billingClient = BillingClient.newBuilder(activity)
                .setListener(purchasesUpdatedListener)
                .enablePendingPurchases(PendingPurchasesParams.newBuilder()
                        .enableOneTimeProducts()
                        .build())
                .enableAutoServiceReconnection()
                .build();
        if (adFree) status = "Ad-free is active on this device.";
    }

    public void initialize() {
        onMainThread(() -> {
            if (destroyed) return;
            connectBilling();
            updateConsent();
        });
    }

    /** Refresh Play ownership when the Activity returns to the foreground. */
    public void onResume() {
        onMainThread(() -> {
            if (destroyed) return;
            if (billingReady) {
                queryOwnedPurchases();
                queryProductDetails();
            } else {
                connectBilling();
            }
            // Ad setup is deliberately gated until the first completed-route break.
            maybeLoadAd();
        });
    }

    public void destroy() {
        onMainThread(() -> {
            if (destroyed) return;
            destroyed = true;
            interstitialAd = null;
            pendingContinue = null;
            billingClient.endConnection();
            billingReady = false;
        });
    }

    public boolean isAdFree() {
        return adFree;
    }

    public String getPriceText() {
        return priceText;
    }

    public boolean canPurchase() {
        return !destroyed && !adFree && billingReady && productDetails != null
                && !TextUtils.isEmpty(priceText) && !"Price unavailable".equals(priceText);
    }

    public void buyRemoveAds() {
        onMainThread(() -> {
            if (destroyed || adFree) return;
            if (!billingReady) {
                setStatus("Google Play is unavailable. You can keep playing offline.");
                connectBilling();
                return;
            }
            // ProductDetails can become stale, so fetch it again immediately before checkout.
            queryProductDetails(details -> launchPurchase(details));
        });
    }

    public void restorePurchases() {
        onMainThread(() -> {
            if (destroyed) return;
            if (!billingReady) {
                setStatus(adFree
                        ? "Google Play is unavailable. Your saved ad-free access still works here."
                        : "Google Play is unavailable. Connect to restore a purchase.");
                connectBilling();
                return;
            }
            setStatus("Checking Google Play purchases…");
            queryOwnedPurchases();
        });
    }

    public boolean privacyOptionsRequired() {
        return consentInformation.getPrivacyOptionsRequirementStatus()
                == ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED;
    }

    public void showPrivacyOptions() {
        onMainThread(() -> {
            if (destroyed) return;
            if (!privacyOptionsRequired()) {
                setStatus("No additional privacy choices are required right now.");
                return;
            }
            UserMessagingPlatform.showPrivacyOptionsForm(activity, error -> {
                if (error != null) setStatus("Privacy options could not be opened. Please try again.");
                else {
                    setStatus("Privacy choices updated.");
                    maybeLoadAd();
                }
                // UMP can change whether Settings must expose the privacy entry point.
                notifyChanged();
            });
        });
    }

    /** Call only after a delivery has finished and gameplay is paused at the route break. */
    public void maybeShowInterstitial(int delivered, @NonNull Runnable continueAction) {
        onMainThread(() -> {
            if (destroyed) return;
            // A duplicate tap while a consent form or full-screen ad is open must not advance
            // the route a second time.
            if (pendingContinue != null) return;

            if (delivered > 0 && !consentCheckpointHandled) {
                consentCheckpointHandled = true;
                if (adFree) {
                    continueAction.run();
                    return;
                }
                if (!consentUpdateComplete) {
                    // Offline or a slow consent service must never hold up the game. Do not retry
                    // within this session; the next app launch performs a fresh UMP update.
                    setStatus("Privacy choices are unavailable offline. You can keep playing.");
                    continueAction.run();
                    return;
                }

                // The initial UMP form is shown only at this safe route break. Never show an
                // interstitial at the same break; preload only after this callback completes.
                pendingContinue = continueAction;
                try {
                    UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity,
                            this::onInitialConsentFormDone);
                } catch (RuntimeException error) {
                    setStatus("Privacy choices could not be opened. Ads will wait until next launch.");
                    runPendingContinue();
                }
                return;
            }

            long lastShown = preferences.getLong(PREF_LAST_AD_TIME, 0);
            long now = System.currentTimeMillis();
            if (delivered <= 0 || delivered % 5 != 0 || adFree
                    || (lastShown > 0 && now - lastShown < AD_COOLDOWN_MS)
                    || !canRequestAds() || interstitialAd == null || pendingContinue != null) {
                continueAction.run();
                return;
            }

            InterstitialAd ad = interstitialAd;
            interstitialAd = null;
            pendingContinue = continueAction;
            ad.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdShowedFullScreenContent() {
                    preferences.edit().putLong(PREF_LAST_AD_TIME, System.currentTimeMillis()).apply();
                }

                @Override
                public void onAdDismissedFullScreenContent() {
                    setStatus("Route break finished.");
                    runPendingContinue();
                    maybeLoadAd();
                }

                @Override
                public void onAdFailedToShowFullScreenContent(@NonNull com.google.android.gms.ads.AdError adError) {
                    setStatus("The ad could not be shown. Continuing your route.");
                    runPendingContinue();
                    maybeLoadAd();
                }
            });
            try {
                ad.show(activity);
            } catch (RuntimeException error) {
                setStatus("The ad could not be shown. Continuing your route.");
                runPendingContinue();
                maybeLoadAd();
            }
        });
    }

    public String getStatus() {
        return status;
    }

    private void connectBilling() {
        if (destroyed || billingReady || billingConnecting) return;
        billingConnecting = true;
        billingClient.startConnection(new BillingClientStateListener() {
            @Override
            public void onBillingSetupFinished(@NonNull BillingResult result) {
                billingConnecting = false;
                if (destroyed) return;
                if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) {
                    setStatus("Google Play purchases are unavailable. The game remains playable.");
                    return;
                }
                billingReady = true;
                queryOwnedPurchases();
                queryProductDetails();
                if (!adFree) setStatus("Google Play is ready.");
            }

            @Override
            public void onBillingServiceDisconnected() {
                billingReady = false;
                if (!destroyed && !adFree) setStatus("Google Play disconnected. The game remains playable.");
            }
        });
    }

    private void queryOwnedPurchases() {
        if (destroyed || !billingReady) return;
        long queryGeneration = ++ownershipQueryGeneration;
        long purchaseGenerationAtStart = purchaseEventGeneration;
        QueryPurchasesParams params = QueryPurchasesParams.newBuilder()
                .setProductType(BillingClient.ProductType.INAPP)
                .build();
        billingClient.queryPurchasesAsync(params, (result, purchases) -> {
            if (destroyed) return;
            // Ignore superseded queries and any result that began before a newer purchase event.
            if (queryGeneration != ownershipQueryGeneration
                    || purchaseGenerationAtStart != purchaseEventGeneration) return;
            if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) {
                // A failed/transient query never erases a previously verified local entitlement.
                if (!adFree) setStatus("Purchases could not be checked. You can keep playing.");
                return;
            }
            boolean owned = false;
            for (Purchase purchase : purchases) {
                if (!purchase.getProducts().contains(PRODUCT_REMOVE_ADS)) continue;
                if (purchase.getPurchaseState() == Purchase.PurchaseState.PURCHASED) {
                    owned = true;
                    acknowledgeIfNeeded(purchase);
                } else if (purchase.getPurchaseState() == Purchase.PurchaseState.PENDING && !adFree) {
                    setStatus("Your purchase is pending. Ad-free access starts after Google Play confirms payment.");
                }
            }
            if (owned) {
                setAdFree(true);
                setStatus("Ad-free is active.");
            } else {
                // An authoritative successful Play query may reflect a refund/revocation.
                setAdFree(false);
                if (!"Your purchase is pending. Ad-free access starts after Google Play confirms payment.".equals(status)) {
                    setStatus("No ad-free purchase was found for this Google Play account.");
                }
                maybeLoadAd();
            }
        });
    }

    private void queryProductDetails() {
        queryProductDetails(details -> { });
    }

    private void queryProductDetails(java.util.function.Consumer<ProductDetails> callback) {
        if (destroyed || !billingReady) {
            callback.accept(null);
            return;
        }
        QueryProductDetailsParams params = QueryProductDetailsParams.newBuilder()
                .setProductList(Collections.singletonList(
                        QueryProductDetailsParams.Product.newBuilder()
                                .setProductId(PRODUCT_REMOVE_ADS)
                                .setProductType(BillingClient.ProductType.INAPP)
                                .build()))
                .build();
        billingClient.queryProductDetailsAsync(params, (result, response) -> {
            if (destroyed) return;
            ProductDetails found = null;
            if (result.getResponseCode() == BillingClient.BillingResponseCode.OK
                    && response != null && response.getProductDetailsList() != null) {
                for (ProductDetails details : response.getProductDetailsList()) {
                    if (PRODUCT_REMOVE_ADS.equals(details.getProductId())) {
                        found = details;
                        break;
                    }
                }
            }
            if (found != null) {
                ProductDetails.OneTimePurchaseOfferDetails offer = firstOffer(found);
                if (offer != null) {
                    productDetails = found;
                    priceText = offer.getFormattedPrice();
                    notifyChanged();
                } else {
                    productDetails = null;
                    priceText = "Price unavailable";
                    setStatus("The remove-ads product has no available purchase offer yet.");
                }
            } else {
                productDetails = null;
                priceText = "Price unavailable";
                if (!adFree) setStatus("Remove-ads purchase is not available yet.");
                notifyChanged();
            }
            callback.accept(found);
        });
    }

    private void launchPurchase(ProductDetails details) {
        if (destroyed || adFree) return;
        ProductDetails.OneTimePurchaseOfferDetails offer = details == null ? null : firstOffer(details);
        if (!billingReady || details == null || offer == null) {
            setStatus("Remove-ads purchase is unavailable. You can keep playing.");
            return;
        }
        productDetails = details;
        priceText = offer.getFormattedPrice();
        BillingFlowParams.ProductDetailsParams detailsParams = BillingFlowParams.ProductDetailsParams.newBuilder()
                .setProductDetails(details)
                .setOfferToken(offer.getOfferToken())
                .build();
        BillingFlowParams flowParams = BillingFlowParams.newBuilder()
                .setProductDetailsParamsList(Collections.singletonList(detailsParams))
                .build();
        BillingResult result = billingClient.launchBillingFlow(activity, flowParams);
        if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) {
            setStatus("Google Play could not start the purchase. No charge was made.");
        } else {
            setStatus("Complete or cancel the purchase in Google Play.");
        }
    }

    private ProductDetails.OneTimePurchaseOfferDetails firstOffer(ProductDetails details) {
        List<ProductDetails.OneTimePurchaseOfferDetails> offers = details.getOneTimePurchaseOfferDetailsList();
        if (offers != null && !offers.isEmpty()) return offers.get(0);
        return details.getOneTimePurchaseOfferDetails();
    }

    private void onPurchasesUpdated(BillingResult result, List<Purchase> purchases) {
        if (destroyed) return;
        if (result.getResponseCode() == BillingClient.BillingResponseCode.OK && purchases != null) {
            boolean pending = false;
            boolean relevantPurchaseEvent = false;
            for (Purchase purchase : purchases) {
                if (!purchase.getProducts().contains(PRODUCT_REMOVE_ADS)) continue;
                relevantPurchaseEvent = true;
                if (purchase.getPurchaseState() == Purchase.PurchaseState.PURCHASED) {
                    setAdFree(true);
                    acknowledgeIfNeeded(purchase);
                    setStatus("Ad-free is active.");
                } else if (purchase.getPurchaseState() == Purchase.PurchaseState.PENDING) {
                    pending = true;
                }
            }
            if (relevantPurchaseEvent) purchaseEventGeneration++;
            if (pending) setStatus("Your purchase is pending. Ad-free access starts after Google Play confirms payment.");
            else if (!adFree) setStatus("Google Play did not confirm an ad-free purchase.");
            return;
        }
        if (result.getResponseCode() == BillingClient.BillingResponseCode.USER_CANCELED) {
            setStatus("Purchase canceled. Nothing was charged.");
        } else {
            setStatus("Google Play could not complete the purchase. The game remains playable.");
        }
    }

    private void acknowledgeIfNeeded(Purchase purchase) {
        if (purchase.isAcknowledged() || destroyed) return;
        AcknowledgePurchaseParams params = AcknowledgePurchaseParams.newBuilder()
                .setPurchaseToken(purchase.getPurchaseToken())
                .build();
        billingClient.acknowledgePurchase(params, result -> {
            if (destroyed) return;
            if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) {
                setStatus("Ad-free is active. Purchase confirmation will retry when you reopen the app online.");
            }
        });
    }

    private void updateConsent() {
        if (!hasAdMobAppId()) {
            setStatus(adFree ? "Ad-free is active." : "Ads are not configured yet. The game remains playable.");
            return;
        }
        ConsentRequestParameters params = new ConsentRequestParameters.Builder().build();
        consentInformation.requestConsentInfoUpdate(activity, params,
                () -> {
                    if (destroyed) return;
                    consentUpdateComplete = true;
                    notifyChanged();
                },
                error -> {
                    if (destroyed) return;
                    if (error != null) setStatus("Privacy choices could not be refreshed. The game remains playable.");
                    notifyChanged();
                });
    }

    private void onInitialConsentFormDone(FormError error) {
        if (destroyed) return;
        if (error != null) {
            setStatus("Privacy choices could not be loaded. Ads will wait until next launch.");
        } else if (adFree) {
            consentFlowCompleted = true;
            setStatus("Ad-free is active.");
        } else {
            // Consent is resolved. canRequestAds() remains the live gate, so a later opt-in
            // through Settings can enable ads without showing the initial form again.
            consentFlowCompleted = true;
            setStatus(consentInformation.canRequestAds()
                    ? "Privacy choices updated."
                    : "Ads are unavailable with the current privacy choices.");
        }
        notifyChanged();
        runPendingContinue();
        // Begin background preparation for a later eligible delivery, never this break.
        maybeLoadAd();
    }

    private boolean canRequestAds() {
        return !destroyed && !adFree && consentFlowCompleted && hasAdMobAppId()
                && consentInformation.canRequestAds();
    }

    private void maybeLoadAd() {
        if (!canRequestAds()) return;
        initializeMobileAdsIfAllowed();
        if (!mobileAdsReady || adLoadInProgress || interstitialAd != null) return;
        String unitId = getInterstitialUnitId();
        if (TextUtils.isEmpty(unitId)) {
            if (!adFree) setStatus("Ads are not configured yet. The game remains playable.");
            return;
        }
        adLoadInProgress = true;
        try {
            InterstitialAd.load(activity, unitId, new AdRequest.Builder().build(), new InterstitialAdLoadCallback() {
                @Override
                public void onAdLoaded(@NonNull InterstitialAd ad) {
                    adLoadInProgress = false;
                    if (destroyed || adFree || !canRequestAds()) return;
                    interstitialAd = ad;
                    setStatus("An ad may appear between deliveries.");
                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError error) {
                    adLoadInProgress = false;
                    interstitialAd = null;
                    if (!destroyed && !adFree) setStatus("No ad is available. You can keep playing.");
                }
            });
        } catch (RuntimeException error) {
            adLoadInProgress = false;
            if (!adFree) setStatus("Ads are unavailable. The game remains playable.");
        }
    }

    private void initializeMobileAdsIfAllowed() {
        if (!canRequestAds() || mobileAdsReady || mobileAdsInitializing) return;
        mobileAdsInitializing = true;
        try {
            MobileAds.initialize(activity, initializationStatus -> {
                mobileAdsInitializing = false;
                if (destroyed) return;
                mobileAdsReady = true;
                maybeLoadAd();
            });
        } catch (RuntimeException error) {
            mobileAdsInitializing = false;
            if (!adFree) setStatus("Ads are unavailable. The game remains playable.");
        }
    }

    private boolean hasAdMobAppId() {
        try {
            ApplicationInfo info = activity.getPackageManager().getApplicationInfo(
                    activity.getPackageName(), PackageManager.GET_META_DATA);
            String appId = info.metaData == null ? null
                    : info.metaData.getString("com.google.android.gms.ads.APPLICATION_ID");
            return !TextUtils.isEmpty(appId) && appId.matches("ca-app-pub-[0-9]+~[0-9]+");
        } catch (PackageManager.NameNotFoundException | RuntimeException error) {
            return false;
        }
    }

    private String getInterstitialUnitId() {
        if ((activity.getApplicationInfo().flags & ApplicationInfo.FLAG_DEBUGGABLE) != 0) {
            return TEST_INTERSTITIAL_ID;
        }
        return activity.getString(R.string.admob_interstitial_id);
    }

    private void setAdFree(boolean value) {
        if (adFree == value) return;
        adFree = value;
        preferences.edit().putBoolean(PREF_AD_FREE, value).apply();
        if (value) {
            interstitialAd = null;
            adLoadInProgress = false;
        }
        notifyChanged();
    }

    private void runPendingContinue() {
        Runnable action = pendingContinue;
        pendingContinue = null;
        if (action != null) action.run();
    }

    private void setStatus(String value) {
        if (value == null || value.equals(status)) return;
        status = value;
        notifyChanged();
    }

    private void notifyChanged() {
        if (destroyed) return;
        onMainThread(changed);
    }

    private void onMainThread(Runnable action) {
        if (Looper.myLooper() == Looper.getMainLooper()) action.run();
        else activity.runOnUiThread(action);
    }

}
