package com.veilshard.game;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.UserMessagingPlatform;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Collections;
import java.util.List;

/** Only Google consent, ads and Play Billing may use the network. */
final class Monetization {
    interface Listener { void changed(); void message(String text); }
    private static final String PRODUCT = "remove_ads";
    private final Activity activity;
    private final Listener listener;
    private final SharedPreferences prefs;
    private final ConsentInformation consent;
    private BillingClient billing;
    private InterstitialAd ad;
    private boolean owned, ownershipKnown, adsInitialized, loading, connecting;
    private String price = "";

    Monetization(Activity activity, Listener listener) {
        this.activity = activity; this.listener = listener;
        prefs = activity.getSharedPreferences("commerce", Context.MODE_PRIVATE);
        owned = prefs.getBoolean("owned", false);
        if (!prefs.contains("firstLaunch")) prefs.edit().putLong("firstLaunch", System.currentTimeMillis()).apply();
        consent = UserMessagingPlatform.getConsentInformation(activity);
        if (!owned) requestConsent();
        if (BuildConfig.PLAY_PUBLIC_KEY.isEmpty()) {
            // The debug app uses Google's test ad unit but cannot sell anything.
            ownershipKnown = BuildConfig.DEBUG;
            maybeInitializeAds();
        } else {
            billing = BillingClient.newBuilder(activity).setListener(this::onPurchasesUpdated)
                    .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
                    .enableAutoServiceReconnection().build();
            connect();
        }
    }

    private void connect() {
        if (billing == null || billing.isReady() || connecting) return;
        connecting = true;
        billing.startConnection(new BillingClientStateListener() {
            @Override public void onBillingSetupFinished(BillingResult result) {
                connecting = false;
                if (result.getResponseCode() == BillingClient.BillingResponseCode.OK) { queryPurchases(false); queryProduct(false); }
                else Log.w("VeilshardBilling", "Setup failed: " + result.getDebugMessage());
            }
            @Override public void onBillingServiceDisconnected() { connecting = false; Log.w("VeilshardBilling", "Play disconnected"); }
        });
    }

    private void requestConsent() {
        ConsentRequestParameters params = new ConsentRequestParameters.Builder().build();
        consent.requestConsentInfoUpdate(activity, params,
                () -> UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity, error -> {
                    if (error != null) Log.w("VeilshardConsent", error.getMessage());
                    maybeInitializeAds(); listener.changed();
                }), error -> { Log.w("VeilshardConsent", error.getMessage()); maybeInitializeAds(); listener.changed(); });
        maybeInitializeAds();
    }

    private void maybeInitializeAds() {
        if (owned || !ownershipKnown || !consent.canRequestAds()) return;
        if (!adsInitialized) { adsInitialized = true; MobileAds.initialize(activity, result -> activity.runOnUiThread(this::loadAd)); }
        else loadAd();
    }

    private void loadAd() {
        if (owned || !ownershipKnown || !consent.canRequestAds() || loading || ad != null) return;
        loading = true;
        InterstitialAd.load(activity, BuildConfig.INTERSTITIAL_ID, new AdRequest.Builder().build(), new InterstitialAdLoadCallback() {
            @Override public void onAdLoaded(InterstitialAd loaded) { loading = false; if (!owned && consent.canRequestAds()) ad = loaded; }
            @Override public void onAdFailedToLoad(LoadAdError error) { loading = false; Log.i("VeilshardAds", "No ad available: " + error.getMessage()); }
        });
    }

    void afterVictory(int kills) {
        long now = System.currentTimeMillis();
        long last = prefs.getLong("lastAd", prefs.getLong("firstLaunch", now));
        if (owned || !ownershipKnown || !consent.canRequestAds() || kills < 4 || kills % 4 != 0 || now - last < 10 * 60_000L || ad == null) return;
        InterstitialAd showing = ad; ad = null;
        showing.setFullScreenContentCallback(new FullScreenContentCallback() {
            @Override public void onAdShowedFullScreenContent() { prefs.edit().putLong("lastAd", System.currentTimeMillis()).apply(); }
            @Override public void onAdDismissedFullScreenContent() { loadAd(); }
            @Override public void onAdFailedToShowFullScreenContent(AdError error) { Log.w("VeilshardAds", error.getMessage()); loadAd(); }
        });
        showing.show(activity);
    }

    String status() {
        if (owned) return "Purchased · ads removed";
        if (BuildConfig.PLAY_PUBLIC_KEY.isEmpty()) return "Play purchase not configured in this build";
        return price.isEmpty() ? "Price available from Google Play" : price + " · one-time purchase";
    }

    void buy() {
        if (owned) { listener.message("Ads are already removed on this device."); return; }
        if (billing == null || !billing.isReady()) { connect(); listener.message("Google Play purchases are not available in this build or connection. Reconnect and try again; gameplay remains available offline."); return; }
        queryProduct(true);
    }

    void restore() {
        if (billing == null || !billing.isReady()) { connect(); listener.message("Connect to Google Play to restore a purchase, then try again. This development build may not be configured for purchases."); return; }
        queryPurchases(true);
    }

    void privacy() {
        if (consent.getPrivacyOptionsRequirementStatus() != ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED) {
            listener.message("Privacy options are not currently available. If you are offline, reconnect and reopen the app. Ads are requested only when the consent SDK allows it."); return;
        }
        UserMessagingPlatform.showPrivacyOptionsForm(activity, error -> {
            ad = null;
            if (error != null) listener.message("Privacy options are unavailable: " + error.getMessage());
            maybeInitializeAds(); listener.changed();
        });
    }

    void onResume() { if (billing != null && billing.isReady()) queryPurchases(false); else connect(); }
    void close() { if (billing != null) billing.endConnection(); }

    private void queryProduct(boolean launch) {
        QueryProductDetailsParams.Product product = QueryProductDetailsParams.Product.newBuilder()
                .setProductId(PRODUCT).setProductType(BillingClient.ProductType.INAPP).build();
        billing.queryProductDetailsAsync(QueryProductDetailsParams.newBuilder().setProductList(Collections.singletonList(product)).build(), (result, details) -> {
            List<ProductDetails> products = details.getProductDetailsList();
            if (result.getResponseCode() != BillingClient.BillingResponseCode.OK || products.isEmpty()) {
                if (launch) listener.message("This purchase is not available in Google Play yet. Please try again later.");
                return;
            }
            ProductDetails item = products.get(0);
            List<ProductDetails.OneTimePurchaseOfferDetails> offers = item.getOneTimePurchaseOfferDetailsList();
            if (offers == null || offers.isEmpty()) { if (launch) listener.message("No purchase offer is currently available."); return; }
            ProductDetails.OneTimePurchaseOfferDetails offer = offers.get(0);
            price = offer.getFormattedPrice(); listener.changed();
            if (launch) {
                BillingFlowParams.ProductDetailsParams productParams = BillingFlowParams.ProductDetailsParams.newBuilder()
                        .setProductDetails(item).setOfferToken(offer.getOfferToken()).build();
                BillingResult started = billing.launchBillingFlow(activity, BillingFlowParams.newBuilder().setProductDetailsParamsList(Collections.singletonList(productParams)).build());
                if (started.getResponseCode() != BillingClient.BillingResponseCode.OK) listener.message("Google Play could not start the purchase: " + started.getDebugMessage());
            }
        });
    }

    private void onPurchasesUpdated(BillingResult result, List<Purchase> purchases) {
        if (result.getResponseCode() == BillingClient.BillingResponseCode.OK && purchases != null) process(purchases, true);
        else if (result.getResponseCode() != BillingClient.BillingResponseCode.USER_CANCELED) listener.message("Google Play could not complete the purchase: " + result.getDebugMessage());
    }

    private void queryPurchases(boolean notify) {
        billing.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.INAPP).build(), (result, purchases) -> {
            if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) {
                if (notify) listener.message("Could not check purchases. Your saved ad-free access is unchanged.");
                return;
            }
            ownershipKnown = true;
            boolean found = process(purchases, notify);
            if (notify && !found) listener.message(owned ? "Ad-free access is already active on this device." : "No completed remove-ads purchase was found for this Play account.");
            maybeInitializeAds(); listener.changed();
        });
    }

    private boolean process(List<Purchase> purchases, boolean notify) {
        boolean found = false;
        for (Purchase purchase : purchases) {
            if (!purchase.getProducts().contains(PRODUCT)) continue;
            if (purchase.getPurchaseState() == Purchase.PurchaseState.PENDING) { found = true; if (notify) listener.message("Your purchase is pending. Ads are removed when Google Play confirms payment."); continue; }
            if (purchase.getPurchaseState() != Purchase.PurchaseState.PURCHASED || !verify(purchase)) { found = true; if (notify) listener.message("The purchase could not be verified on this device. Please try restore again."); continue; }
            found = true;
            if (!prefs.edit().putBoolean("owned", true).commit()) { if (notify) listener.message("Could not save your purchase. Please try restore again."); continue; }
            owned = true; ad = null;
            if (!purchase.isAcknowledged()) billing.acknowledgePurchase(AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build(), result -> {
                if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) Log.w("VeilshardBilling", "Acknowledgement will be retried: " + result.getDebugMessage());
            });
            if (notify) listener.message("Thank you. Ads are permanently removed for this Play purchase.");
            listener.changed();
        }
        return found;
    }

    private boolean verify(Purchase purchase) {
        try {
            byte[] key = Base64.decode(BuildConfig.PLAY_PUBLIC_KEY, Base64.DEFAULT);
            Signature verifier = Signature.getInstance("SHA1withRSA");
            verifier.initVerify(KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(key)));
            verifier.update(purchase.getOriginalJson().getBytes(java.nio.charset.StandardCharsets.UTF_8));
            return verifier.verify(Base64.decode(purchase.getSignature(), Base64.DEFAULT));
        } catch (Exception e) { Log.e("VeilshardBilling", "Purchase verification failed", e); return false; }
    }
}
