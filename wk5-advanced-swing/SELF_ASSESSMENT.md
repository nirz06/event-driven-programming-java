# Week 5 Advanced Swing - Self Assessment

## Demonstrations

- [ ] `ContactListDemo` uses `JList` with a custom list cell renderer.
- [ ] Contact status icons distinguish online, away, and offline entries.
- [ ] Selecting a contact updates the information area.
- [ ] `StudentTableDemo` uses `JTable` with a custom `TableModel`.
- [ ] The student table allows editing only in the Name and Grade columns.
- [ ] Rows can be added, deleted, and cleared with confirmation where appropriate.
- [ ] GPA values below 3.0 are highlighted in red.
- [ ] `FileExplorerDemo` builds a hierarchical `JTree`.
- [ ] Selecting a tree node displays its name and level.
- [ ] `FileExplorerDemo` uses a `JTabbedPane` and `JSplitPane`.
- [ ] `MiniEditor` provides menu bar, toolbar, text area, and status bar components.
- [ ] `MiniEditor` opens, saves, and creates text files through `JFileChooser`.
- [ ] Mini Editor supports cut, copy, paste, about, exit confirmation, and live word count.
- [ ] `FileManager` combines a folder tree, file table, menu bar, toolbar, and status bar.
- [ ] The file manager can navigate between folders and refresh the current directory.

## Reflection

1. Renderers control how Swing displays a value in a component without changing the underlying data. Custom renderers can add icons, colors, fonts, borders, or alignment.
2. `JList` uses `ListCellRenderer`; `JTable` uses cell renderers and models; `JTree` uses tree nodes and renderers. Models separate data and behavior from presentation.
3. `DefaultTableModel` stores table rows and columns and supports adding or removing rows. `isCellEditable()` can restrict which cells the user may edit.
4. `JTree` represents hierarchy as `DefaultMutableTreeNode` objects inside a `TreeModel`. Selection listeners retrieve the node and update related interface content.
5. `JSplitPane` divides the interface into resizable regions, while `JTabbedPane` organizes related views behind tabs.
6. `JMenuBar`, `JMenu`, and `JMenuItem` provide application commands. A `JToolBar` exposes frequently used actions as buttons.
7. `JFileChooser` supports open and save dialogs. File operations should handle `IOException` and provide user-visible error messages.
8. The file manager capstone combines component models, selection events, double-click navigation, file metadata, custom rendering, menus, and dialogs into one application.

## Testing

- [ ] Run `ContactListDemo` and confirm online, away, and offline contacts display appropriate icons.
- [ ] Confirm selecting a contact updates the information text without handling intermediate selection events.
- [ ] Run `StudentTableDemo` and confirm Name and Grade are editable while ID, Age, and GPA are protected.
- [ ] Add a student and confirm it appears with a generated ID.
- [ ] Delete a selected row and clear all rows only after confirmation.
- [ ] Confirm GPAs below 3.0 use red text.
- [ ] Run `FileExplorerDemo` and expand folders; confirm node selection shows the node name and level.
- [ ] Switch between the General and Appearance tabs and confirm both panels display correctly.
- [ ] Run `MiniEditor`, open a text file, edit it, and save it with Save or Save As.
- [ ] Confirm cut, copy, paste, word count, about, and exit confirmation work.
- [ ] Run `FileManager` and confirm the home folder loads without blocking the interface for normal use.
- [ ] Select folders in the tree and confirm the right table updates.
- [ ] Use Home, Up Folder, and Refresh, and confirm navigation results in the correct status and title.
- [ ] Double-click a folder to enter it and double-click a file to show file information.
