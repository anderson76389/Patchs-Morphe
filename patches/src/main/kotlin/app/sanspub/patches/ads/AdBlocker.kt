package app.sanspub.patches.ads

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.classDefByOrNull
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.util.returnEarly

/** Une classe publique d'un SDK publicitaire et ses méthodes qui chargent une pub. */
internal class AdLoader(val type: String, vararg val methods: String)

private const val GMA = "Lcom/google/android/gms/ads"
private const val GMA_NEXT = "Lcom/google/android/libraries/ads/mobile/sdk"

/**
 * Bannières, pubs natives et plein écran.
 *
 * Les classes réservées aux pubs avec récompense (RewardedAd...) sont volontairement absentes :
 * les bloquer supprimerait des bonus que l'utilisateur demande lui-même.
 */
internal val STANDARD_ADS = listOf(
    // Google AdMob / Ad Manager
    AdLoader("$GMA/BaseAdView;", "loadAd"),
    AdLoader("$GMA/AdLoader;", "loadAd", "loadAds"),
    AdLoader("$GMA/admanager/AdManagerAdView;", "loadAd"),
    AdLoader("$GMA/admanager/AdManagerInterstitialAd;", "load"),
    AdLoader("$GMA/interstitial/InterstitialAd;", "load"),
    AdLoader("$GMA/appopen/AppOpenAd;", "load"),
    // Google Mobile Ads nouvelle génération. Le code Kotlin appelle directement Companion.
    AdLoader("$GMA_NEXT/banner/AdView;", "loadAd"),
    AdLoader("$GMA_NEXT/banner/BannerAd;", "load"),
    AdLoader("$GMA_NEXT/banner/BannerAd\$Companion;", "load"),
    AdLoader("$GMA_NEXT/interstitial/InterstitialAd;", "load"),
    AdLoader("$GMA_NEXT/interstitial/InterstitialAd\$Companion;", "load"),
    AdLoader("$GMA_NEXT/appopen/AppOpenAd;", "load"),
    AdLoader("$GMA_NEXT/appopen/AppOpenAd\$Companion;", "load"),
    AdLoader("$GMA_NEXT/nativead/NativeAdLoader;", "load"),
    AdLoader("$GMA_NEXT/nativead/NativeAdLoader\$Companion;", "load"),
    // AppLovin
    AdLoader("Lcom/applovin/adview/AppLovinAdView;", "loadNextAd"),
    AdLoader("Lcom/applovin/mediation/ads/MaxAdView;", "loadAd"),
    AdLoader("Lcom/applovin/mediation/ads/MaxInterstitialAd;", "loadAd"),
    AdLoader("Lcom/applovin/mediation/ads/MaxAppOpenAd;", "loadAd"),
    AdLoader("Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;", "loadAd"),
    // ironSource / LevelPlay
    AdLoader("Lcom/ironsource/mediationsdk/IronSource;", "loadInterstitial", "loadBanner",
        "loadISDemandOnlyInterstitial", "loadISDemandOnlyBanner"),
    AdLoader("Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;", "loadAd"),
    AdLoader("Lcom/unity3d/ironsourceads/banner/BannerAdLoader;", "loadAd"),
    AdLoader("Lcom/unity3d/ironsourceads/interstitial/InterstitialAdLoader;", "loadAd"),
    AdLoader("Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;", "loadAd"),
    AdLoader("Lcom/unity3d/mediation/interstitial/LevelPlayInterstitialAd;", "loadAd"),
    // Unity Ads, formats sans récompense
    AdLoader("Lcom/unity3d/services/banners/BannerView;", "load"),
    AdLoader("Lcom/unity3d/ads/BannerAd;", "load"),
    AdLoader("Lcom/unity3d/ads/BannerAd\$Companion;", "load"),
    AdLoader("Lcom/unity3d/ads/InterstitialAd;", "load"),
    AdLoader("Lcom/unity3d/ads/InterstitialAd\$Companion;", "load"),
    // Meta Audience Network
    AdLoader("Lcom/facebook/ads/AdView;", "loadAd"),
    AdLoader("Lcom/facebook/ads/InterstitialAd;", "loadAd"),
    AdLoader("Lcom/facebook/ads/NativeAdBase;", "loadAd"),
    // Criteo
    AdLoader("Lcom/criteo/publisher/CriteoBannerView;", "loadAd", "loadAdWithDisplayData"),
    AdLoader("Lcom/criteo/publisher/CriteoInterstitial;", "loadAd", "loadAdWithDisplayData"),
    // Vungle / Liftoff, InMobi
    AdLoader("Lcom/vungle/ads/VungleBannerView;", "load"),
    AdLoader("Lcom/inmobi/ads/InMobiBanner;", "load"),
    AdLoader("Lcom/inmobi/ads/InMobiNative;", "load"),
)

/** SDK où les pubs avec récompense passent par les mêmes méthodes que les autres. */
internal val SHARED_WITH_REWARDED_ADS = listOf(
    AdLoader("Lcom/unity3d/ads/UnityAds;", "load"),
    AdLoader("Lcom/startapp/sdk/adsbase/StartAppAd;", "load", "loadAd"),
    AdLoader("Lcom/inmobi/ads/InMobiInterstitial;", "load"),
    AdLoader("Lcom/vungle/ads/BaseAd;", "load"),
)

/** Neutralise les méthodes trouvées. Les SDK absents de l'application sont ignorés. */
internal fun blockAds(loaders: List<AdLoader>) {
    var patched = 0

    loaders.forEach { loader ->
        if (classDefByOrNull(loader.type) == null) return@forEach

        mutableClassDefBy(loader.type).methods
            .filter { it.name in loader.methods && it.returnType == "V" && it.implementation != null }
            .forEach {
                it.returnEarly()
                patched++
            }
    }

    if (patched == 0) throw PatchException("No known ad SDK found (missing or obfuscated).")
}
