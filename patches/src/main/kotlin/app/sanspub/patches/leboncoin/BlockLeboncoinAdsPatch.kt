package app.sanspub.patches.leboncoin

import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch
import app.sanspub.patches.ads.STANDARD_ADS
import app.sanspub.patches.ads.blockAds

private val COMPATIBILITY_LEBONCOIN = Compatibility(
    name = "leboncoin",
    packageName = "fr.leboncoin",
    appIconColor = 0xEC5A13,
    // TODO: ajouter la version exacte une fois le patch testé sur la vraie application.
    targets = listOf(AppTarget(version = null, isExperimental = true)),
)

@Suppress("unused")
val blockLeboncoinAdsPatch = patch(
    name = "Block leboncoin ads",
    description = "Blocks the ads displayed by ad networks. Listings promoted by sellers are not affected.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_LEBONCOIN)

    execute { blockAds(STANDARD_ADS) }
}
