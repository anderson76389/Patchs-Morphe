package app.sanspub.patches.ads

import app.morphe.patcher.patch.patch

// Sans compatibleWith(), ces patches sont universels : proposés pour toutes les applications.

@Suppress("unused")
val blockAdsPatch = patch(
    name = "Block ads",
    description = "Blocks banner, native and full screen ads of common ad SDKs. Rewarded ads keep working.",
    default = false,
) {
    execute { blockAds(STANDARD_ADS) }
}

@Suppress("unused")
val blockSharedAdsPatch = patch(
    name = "Block ads including rewarded",
    description = "Blocks Unity Ads, Start.io, InMobi and Vungle ads. Bonuses earned by watching these ads stop working.",
    default = false,
) {
    execute { blockAds(SHARED_WITH_REWARDED_ADS) }
}
