# Week 3 Swing GUI - Self Assessment

## Demonstrations

- [ ] `FirstWindow` creates and displays a centered `JFrame`.
- [ ] GUI creation is scheduled with `SwingUtilities.invokeLater`.
- [ ] `ComponentShowcase` displays labels, text fields, password fields, checkboxes, radio buttons, and a combo box.
- [ ] `ComponentShowcase` includes a text area inside a scroll pane and styled buttons.
- [ ] Radio buttons are grouped so only one gender option can be selected.
- [ ] `FlowLayoutDemo` arranges components in a left-to-right flow.
- [ ] `GridLayoutDemo` creates a regular calculator-style grid.
- [ ] `BorderLayoutDemo` places components in all five border regions.
- [ ] `CombinedLayoutDemo` combines `BorderLayout`, `FlowLayout`, and `GridLayout`.
- [ ] `FreezeDemo` demonstrates how blocking the EDT freezes the interface.
- [ ] `FixedDemo` performs work on a background thread and updates the UI on the EDT.
- [ ] `StudentPortal` combines Swing components and nested layout managers into a complete mockup.

## Reflection

1. Swing components are generally created and modified on the Event Dispatch Thread (EDT), the dedicated thread that processes GUI events and painting.
2. `SwingUtilities.invokeLater()` schedules GUI setup or UI updates on the EDT.
3. `JFrame` is the main application window, while `JPanel` is a container used to group components and organize sections of an interface.
4. `FlowLayout` arranges components in sequence and wraps them as needed. `GridLayout` gives every component a similarly sized cell. `BorderLayout` divides a container into north, south, east, west, and center regions.
5. Nested layout managers divide a complex interface into smaller sections, with each section using the layout that best fits its content.
6. Running a long operation on the EDT blocks event handling and painting, causing the interface to freeze. The work should run in a background thread, and UI updates should return to the EDT through `SwingUtilities.invokeLater()`.

## Testing

- [ ] Run `FirstWindow` and confirm the window opens at the center of the screen.
- [ ] Run `ComponentShowcase` and confirm that all components are visible and the radio buttons behave as a group.
- [ ] Run each layout demo and confirm components appear in the expected arrangement.
- [ ] Run `FreezeDemo` and observe that the interface becomes unresponsive for the five-second delay.
- [ ] Run `FixedDemo` and confirm the status changes to Working, then Done, without freezing the interface.
- [ ] Run `StudentPortal` and confirm the header, sidebar, stat cards, announcements, and status bar are displayed.
