# Q2: GitHub Actions Workflow

The workflow at the repository root (`.github/workflows/q2-android.yml`) runs the Q2 unit tests and builds the debug APK on every push and pull request. The APK is uploaded as the `q2-debug-apk` artifact for 14 days.

## Run and download

After the workflow finishes successfully, open the repository's **Actions** tab, select the **Q2 Android CI** run, and download `q2-debug-apk` from its artifacts.
