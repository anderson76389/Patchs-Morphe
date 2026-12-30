# Sans Pub Patches

Patches anti-pub à utiliser avec Morphe. Projet indépendant, non affilié à Morphe.

## ❓ About

- **Block ads** : bannières, pubs natives et plein écran, pour toutes les applications. Les pubs avec récompense restent disponibles.
- **Block ads including rewarded** : Unity Ads, Start.io, InMobi et Vungle. Les bonus obtenus en regardant ces pubs ne marchent plus.
- **Block leboncoin ads** : les pubs des régies dans leboncoin (expérimental).

Ces patches ne débloquent aucun contenu payant.

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/xyz-user/xyz-patches

<a href="https://morphe.software/add-source?github=xyz-user/xyz-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches list

<!-- PATCHES_START -->

<!-- Do not modify this section by hand. The patch list is generated when release.yml creates a new release.
     
     This section shows one row for each app. The details of each patch are in PATCHES.md,
     which is generated at the same time.

     If you wish to manually keep this list updated then remove the PATCHES_START and PATCHES_END 
     comment blocks entirely. -->

#### A list of your patches will automatically be shown here after your first patches release is created.

&nbsp;

<!-- The patches end tag is intentionally placed here so the first release will clean up 
     this readme of all developer instructions above. -->
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

Sans Pub Patches are licensed under the [GNU General Public License v3.0](LICENSE)
