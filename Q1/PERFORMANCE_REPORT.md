# Q1: Performance Optimization Lab

## Changes made

- Replaced the placeholder screen with a `RecyclerView` backed by `ListAdapter` and `DiffUtil`.
- Generates a 5,000 item catalog on a single background executor and only submits the result to the adapter on the main thread.
- Uses a compact, single `TextView` row, a `LinearLayoutManager`, and fixed-size optimization.

## Profiler comparison

Capture both runs on the same device/emulator, with the same app state and the list fully loaded. Record a 60-second idle scroll session in Android Studio Profiler. The original scaffold was a static Hello World screen; it did not contain a list, so collect its baseline by first profiling the original app version (or report the baseline as not comparable).

| Build | Scenario | CPU average (%) | Memory after load (MB) | Evidence |
|---|---|---:|---:|---|
| Before | Original scaffold, same device and 60-second session | Pending device measurement | Pending device measurement | Attach Android Studio Profiler capture |
| After | 5,000-row catalog, same device and 60-second session | Pending device measurement | Pending device measurement | Attach Android Studio Profiler capture |

Profiler readings are intentionally left blank until measured on a real emulator/device; estimated numbers would not be valid evidence.
