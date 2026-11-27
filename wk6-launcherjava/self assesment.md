# Week 6 JavaFX Self-Assessment

## Skills checklist

Rate your confidence for each skill from **1 (not yet confident)** to **5 (very confident)**.

| Skill | Confidence (1–5) |
|---|---:|
| Explain the relationship between a `Stage`, `Scene`, and JavaFX nodes | ___ |
| Build a JavaFX window programmatically | ___ |
| Choose and use `HBox`, `VBox`, `GridPane`, and `BorderPane` | ___ |
| Load an interface from an FXML resource | ___ |
| Connect FXML controls to a controller with `@FXML` | ___ |
| Handle button actions and validate user input | ___ |
| Compose a dashboard from reusable JavaFX layout panes | ___ |

## Reflection

### What did I build?

I created a basic JavaFX application, a layout demonstration, an FXML login screen with a controller, and a SaaS-style dashboard. I also configured the Maven project to use Java 17 and JavaFX 21.

### What did I learn?

I learned how JavaFX applications display a scene on a stage, how layout panes organize controls, and how FXML separates interface markup from controller logic. I also practiced connecting controls to event handlers and validating login input.

### What was challenging, and how did I address it?

Organizing Java files into the correct Maven package and resource folders was challenging. I aligned the package structure with `src/main/java` and placed the FXML resource under `src/main/resources` so the application can load it by its classpath location.

### What would I improve next?

I would run each application and test the login cases, then improve the login feedback and add actions to the dashboard navigation. I would also revisit any skills where I rated my confidence below 4.

## Final self-assessment

The project gives me practice with the main JavaFX concepts from this week. Before considering it fully verified, I should launch the applications and confirm that the layouts display and the FXML login actions work as expected.
