# Week 8 JavaFX Properties and Bindings - Self Assessment

## Demonstrations

- [ ] `Person` exposes observable `name` and `age` properties with getters and setters.
- [ ] `ListenerDemo` demonstrates invalidation and change listeners.
- [ ] `UnidirectionalDemo` updates the greeting when the name field changes.
- [ ] `BidirectionalDemo` keeps the slider and text field synchronized.
- [ ] `ReactiveFormApp` updates the character count and preview as the form changes.
- [ ] The submit button remains disabled until the form is valid.
- [ ] The bio field cannot exceed 150 characters for submission.

## Reflection

1. JavaFX properties hold observable values and notify listeners when those values change.
2. An `InvalidationListener` reports that a value is no longer valid, while a `ChangeListener` receives the old and new values.
3. A unidirectional binding makes one property follow another; the bound property cannot be set directly until it is unbound.
4. A bidirectional binding keeps both properties synchronized. A `StringConverter` is needed when their value types differ.
5. Bindings can derive values and validation state from other properties, allowing the UI to react automatically without manually updating each control.

## Testing

- [ ] Run `ListenerDemo` and confirm that changing the name reports updates, while setting it to the same value again reports no change.
- [ ] Run `UnidirectionalDemo` and confirm the greeting follows the text field.
- [ ] Run `BidirectionalDemo` and confirm edits in either control update the other.
- [ ] Run `ReactiveFormApp` and confirm empty or invalid fields disable Submit.
- [ ] Confirm a valid name, email containing `@`, and bio of at most 150 characters enable Submit.
- [ ] Confirm the character count and preview update while typing.
