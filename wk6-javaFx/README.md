# Week 6 JavaFX

This Maven project contains all five activities from the Week 6 JavaFX guide.

## Applications

- `edu.wk6.Main` - programmatic Hello JavaFX application
- `edu.wk6.LayoutDemo` - VBox, HBox, GridPane, and BorderPane demonstration
- `edu.wk6.FXMLApp` - login screen loaded from FXML
- `edu.wk6.LoginController` - login button event handling
- `edu.wk6.DashboardApp` - SaaS-style dashboard capstone

## Run in VS Code

Open the Command Palette and select **Tasks: Run Task**, then choose a JavaFX task.

The login demo accepts username `admin` with password `password123`, `password`, or `1234`.

You can also run the demos from the terminal:

```powershell
mvn javafx:run
mvn -DmainClass=edu.wk6.LayoutDemo javafx:run
mvn -DmainClass=edu.wk6.FXMLApp javafx:run
mvn -DmainClass=edu.wk6.DashboardApp javafx:run
```
