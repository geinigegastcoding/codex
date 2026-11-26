plugins {
    id("com.android.application")
}

val admobAppId = providers.gradleProperty("LANTERN_ADMOB_APP_ID")
val admobInterstitialId = providers.gradleProperty("LANTERN_ADMOB_INTERSTITIAL_ID")

val validateReleaseAdMobIds = tasks.register("validateReleaseAdMobIds") {
    doLast {
        val appId = admobAppId.orNull?.trim().orEmpty()
        val interstitialId = admobInterstitialId.orNull?.trim().orEmpty()
        val appIdPattern = Regex("^ca-app-pub-[0-9]{16}~[0-9]{10}$")
        val adUnitPattern = Regex("^ca-app-pub-[0-9]{16}/[0-9]{10}$")
        val testPublisherId = "3940256099942544"

        if (appId.isBlank() || !appIdPattern.matches(appId)
            || appId.startsWith("ca-app-pub-${testPublisherId}~")) {
            throw GradleException("Release builds require a real AdMob app ID in LANTERN_ADMOB_APP_ID.")
        }
        if (interstitialId.isBlank() || !adUnitPattern.matches(interstitialId)
            || interstitialId.startsWith("ca-app-pub-${testPublisherId}/")) {
            throw GradleException("Release builds require a real AdMob interstitial unit in LANTERN_ADMOB_INTERSTITIAL_ID.")
        }
    }
}

android {
    namespace = "com.lanternpost.game"
    compileSdk = 37
    buildFeatures { resValues = true }

    defaultConfig {
        applicationId = "com.lanternpost.game"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
        manifestPlaceholders["adMobAppId"] =
            admobAppId.orElse("ca-app-pub-3940256099942544~3347511713").get()
        resValue("string", "admob_interstitial_id", admobInterstitialId.orElse("").get())
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

androidComponents.onVariants(androidComponents.selector().withBuildType("release")) { variant ->
    val variantName = variant.name
    tasks.configureEach {
        val isArtifactPackaging = name.startsWith("package", ignoreCase = true)
                || name.startsWith("bundle", ignoreCase = true)
        if (isArtifactPackaging && name.contains(variantName, ignoreCase = true)) {
            dependsOn(validateReleaseAdMobIds)
        }
    }
}

dependencies {
    implementation("com.android.billingclient:billing:9.1.0")
    implementation("com.google.android.gms:play-services-ads:25.4.0")
    implementation("com.google.android.ump:user-messaging-platform:4.0.0")
}
