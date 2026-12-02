# Q2: GitHub Actions Workflow

The workflow at `.github/workflows/android.yml` runs unit tests and assembles the debug APK on every push (and pull request). It uploads the APK as the `q2-debug-apk` workflow artifact for 14 days.

## Run and download

1. Create a GitHub repository and push this project folder (`Q2`) to it.
2. Open **Actions**, select **Android CI**, and wait for the run to complete.
3. Open the successful run and download `q2-debug-apk` under **Artifacts**.

This workspace is not connected to a GitHub remote, so no push or hosted artifact is claimed here.
