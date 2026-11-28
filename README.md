This is a Kotlin Multiplatform project targeting Android, Web.

- Android app: [androidApp](./androidApp)
- Web app (Kotlin/JS + Kotlin/Wasm): [webApp](./webApp)
- Shared Compose Multiplatform UI: [shared](./shared)

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- Web app:
  - Wasm target (faster, modern browsers): `./gradlew :webApp:wasmJsBrowserDevelopmentRun`
  - JS target (slower, supports older browsers): `./gradlew :webApp:jsBrowserDevelopmentRun`

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`
- Web tests:
  - Wasm target: `./gradlew :shared:wasmJsTest`
  - JS target: `./gradlew :shared:jsTest`

### Releases

Releases are automated with GitHub Actions:

- [`.github/workflows/release.yml`](./.github/workflows/release.yml) — runs on tags matching `v*`
  (or manually via **Actions → Release → Run workflow**). It builds the Android APK/AAB
  (`assembleRelease` / `bundleRelease`) plus the Kotlin/JS web bundle, uploads them as workflow
  artifacts and publishes them in a GitHub Release with generated release notes.
- [`.github/workflows/pages.yml`](./.github/workflows/pages.yml) — builds
  `:webApp:jsBrowserDistribution` and deploys it to GitHub Pages on every push to `main` that touches
  web/shared code, and on every `v*` tag.

Cut a release with:

```bash
git tag v1.0.0
git push origin v1.0.0
```

The tag name (without the `v`) becomes `versionName` and the workflow run number becomes `versionCode`.

> **Signing:** release builds are signed with the Android debug key so `assembleRelease` artifacts are
> installable without managing CI secrets. That is fine for a portfolio project, but a real upload
> keystore (kept out of the repo and injected via CI secrets) is required before publishing to Google Play.

### Web app on GitHub Pages

The web app is published at **https://eduardocodigo0.github.io/CineList/**.

One-time repository setup:

1. **Settings → Pages → Build and deployment → Source: GitHub Actions**
2. **Settings → Actions → General → Workflow permissions → Read and write permissions**
   (required by the release workflow to create the GitHub Release)

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html),
[Compose Multiplatform](https://kotlinlang.org/compose-multiplatform/),
[Kotlin/Wasm](https://kotl.in/wasm/)…

We would appreciate your feedback on Compose/Web and Kotlin/Wasm in the public Slack channel [#compose-web](https://slack-chats.kotlinlang.org/c/compose-web).
If you face any issues, please report them on [YouTrack](https://youtrack.jetbrains.com/newIssue?project=CMP).