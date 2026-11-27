# Week 7 JavaFX Event Handling - Self Assessment

## Demonstrations

- [ ] Event propagation uses a capturing filter and bubbling handlers.
- [ ] Mouse movement coordinates are displayed in the `MouseKeyDemo`.
- [ ] Keyboard arrow keys move the circle within the scene boundaries.
- [ ] A label can be dragged onto the drop target.
- [ ] The drop target provides visual drag feedback.
- [ ] The source label is disabled after a successful drop.
- [ ] `LoginSuccessEvent` includes the username payload.
- [ ] The custom event is fired and handled successfully.

## Reflection

1. Event filters run during the capture phase, while event handlers run on the target and during the bubbling phase.
2. `consume()` stops an event from continuing to the next event-processing phase or handler.
3. `setOnMouseMoved()` tracks mouse movement, while `setOnKeyPressed()` handles keyboard input.
4. Drag-and-drop requires a drag source, a dragboard, a drop target, accepted transfer modes, and drop-completion feedback.
5. Custom events are created by extending `javafx.event.Event`, defining an `EventType`, and firing the event with `Node.fireEvent(...)`.

## Testing

- [ ] `EventPropagationDemo` prints the root filter, button handler, and root handler in the expected order.
- [ ] `MouseKeyDemo` moves the circle only within its configured horizontal and vertical bounds.
- [ ] `DragDropDemo` completes a drop and disables the source label.
- [ ] `CustomEventDemo` displays the entered username after login.
