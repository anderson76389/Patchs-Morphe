# Sans Pub Patches

Patches anti-pub à utiliser avec Morphe. Projet indépendant, non affilié à Morphe.

## ❓ About

- **Block ads** : bannières, pubs natives et plein écran, pour toutes les applications. Les pubs avec récompense restent disponibles.
- **Block ads including rewarded** : Unity Ads, Start.io, InMobi et Vungle. Les bonus obtenus en regardant ces pubs ne marchent plus.
- **Block leboncoin ads** : les pubs des régies dans leboncoin (expérimental).

Ces patches ne débloquent aucun contenu payant.

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/anderson76389/sans-pub-patches

<a href="https://morphe.software/add-source?github=anderson76389/sans-pub-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches list

<!-- PATCHES_START -->
> **[v1.0.0](https://github.com/anderson76389/sans-pub-patches/releases/tag/v1.0.0)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`main`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**3 patches** across **1 app**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**leboncoin**](PATCHES.md#leboncoin-frleboncoin) | 1 | — | [`fr.leboncoin`](https://play.google.com/store/apps/details?id=fr.leboncoin) |
| 2 | [**Universal**](PATCHES.md#universal) | 2 | — | — |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

Sans Pub Patches are licensed under the [GNU General Public License v3.0](LICENSE)
