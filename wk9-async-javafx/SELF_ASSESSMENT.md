# Week 9 Asynchronous JavaFX - Self Assessment

## Demonstrations

- [ ] `FreezeDemo` shows the effect of running blocking work on the JavaFX Application Thread.
- [ ] `TaskDemo` uses `Task<Void>` to run work in a background thread.
- [ ] `TaskDemo` disables its button while work is running and restores it after success.
- [ ] `TaskDemo` updates the JavaFX UI through the task succeeded event.
- [ ] `ProgressDemo` updates a progress bar and status message during a download simulation.
- [ ] `ProgressDemo` binds UI properties to task properties.
- [ ] `ServiceDemo` uses `Service<String>` to manage reusable background work.
- [ ] `ServiceDemo` supports restart or resynchronization after each completed run.
- [ ] `ServiceDemo` can cancel an active synchronization operation.
- [ ] The service demo exposes success and failure feedback and resets its controls.
- [ ] Maven wrapper and launch configuration support running the JavaFX applications.

## Reflection

1. The JavaFX Application Thread processes UI events and painting. Blocking it with `Thread.sleep()` or a long operation prevents the interface from responding.
2. A `Task` represents one background operation and provides lifecycle callbacks, progress properties, message properties, and a final result.
3. A `Service` wraps task creation and manages repeated or cancelable work. It is appropriate for operations that can be restarted or reused.
4. `updateProgress()` and `updateMessage()` report background progress safely. UI controls can bind to the task's progress and message properties.
5. Succeeded and failed callbacks should be used to update application state after the operation finishes.
6. JavaFX UI controls must be updated on the JavaFX Application Thread. Task event callbacks and property bindings provide thread-safe ways to communicate with the UI.
7. Cancellation is cooperative; background code should check `isCancelled()` and stop work as soon as possible.

## Testing

- [ ] Run `FreezeDemo` and confirm the window becomes unresponsive during the five-second delay.
- [ ] Run `TaskDemo` and confirm `Processing...` appears while the task runs.
- [ ] Confirm `TaskDemo` becomes enabled again and displays `Task Complete!` after five seconds.
- [ ] Run `ProgressDemo` and confirm the progress bar moves from 0 to 100 percent.
- [ ] Confirm the status message reports the changing percentage and then `Download Complete!`.
- [ ] Run `ServiceDemo` and confirm the spinner becomes visible and Sync Data becomes disabled.
- [ ] Confirm a completed synchronization reports `Data Synced Successfully!` and restores the controls.
- [ ] Start synchronization, select Cancel, and confirm the status reports `Sync Cancelled.`.
- [ ] Confirm the service can be started again after completion or cancellation.
