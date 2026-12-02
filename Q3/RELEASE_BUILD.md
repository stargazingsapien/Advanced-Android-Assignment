# Q3: Signed Release APK and AAB

Release minification and resource shrinking are enabled in `app/build.gradle.kts`. A local signing key was generated as `release-key.jks`; its password configuration is in ignored `signing.properties`. Keep both files private and back them up securely. Never commit them. Loss of the key prevents future updates signed with the same identity.

Build both formats from this project directory:

```powershell
./gradlew assembleRelease bundleRelease
```

Outputs:

- `app/build/outputs/apk/release/app-release.apk`
- `app/build/outputs/bundle/release/app-release.aab`

The release build uses R8 and resource shrinking. Verify the APK signature with `apksigner verify --verbose app/build/outputs/apk/release/app-release.apk` and inspect the AAB using `bundletool` before submission.
