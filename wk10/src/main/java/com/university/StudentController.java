package com.university;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class StudentController {
    @FXML private TextField registrationNumberField;
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private ComboBox<Integer> programComboBox;
    @FXML private Button saveButton;
    @FXML private Button refreshButton;
    @FXML private Label statusLabel;
    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, Number> studentIdColumn;
    @FXML private TableColumn<Student, String> registrationNumberColumn;
    @FXML private TableColumn<Student, String> firstNameColumn;
    @FXML private TableColumn<Student, String> lastNameColumn;
    @FXML private TableColumn<Student, String> emailColumn;
    @FXML private TableColumn<Student, Number> programIdColumn;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor(r -> {
                Thread thread = new Thread(r, "student-database-worker");
                thread.setDaemon(true);
                return thread;
            });

    @FXML
    public void initialize() {
        studentIdColumn.setCellValueFactory(cell -> cell.getValue().studentIdProperty());
        registrationNumberColumn.setCellValueFactory(cell -> cell.getValue().registrationNumberProperty());
        firstNameColumn.setCellValueFactory(cell -> cell.getValue().firstNameProperty());
        lastNameColumn.setCellValueFactory(cell -> cell.getValue().lastNameProperty());
        emailColumn.setCellValueFactory(cell -> cell.getValue().emailProperty());
        programIdColumn.setCellValueFactory(cell -> cell.getValue().programIdProperty());

        programComboBox.getItems().setAll(1, 2, 3);
        programComboBox.getSelectionModel().selectFirst();

        bindSaveButton();

        loadStudents();
    }

    @FXML
    public void saveStudent() {
        String registrationNumber = registrationNumberField.getText().trim();
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String email = registrationNumber + "@university.edu";
        Integer programId = programComboBox.getValue();

        AddStudentTask task = new AddStudentTask(
                registrationNumber, firstName, lastName, email, programId);
        saveButton.setDisable(true);
        statusLabel.setText("Saving student...");

        task.setOnSucceeded(event -> {
            statusLabel.setText("Student saved successfully.");
            clearForm();
            bindSaveButton();
            loadStudents();
        });
        task.setOnFailed(event -> showError("Could not save student", task.getException()));
        executor.execute(task);
    }

    @FXML
    public void loadStudents() {
        LoadStudentsTask task = new LoadStudentsTask();
        refreshButton.setDisable(true);
        statusLabel.setText("Loading students...");

        task.setOnSucceeded(event -> {
            ObservableList<Student> students = task.getValue();
            studentTable.setItems(students);
            refreshButton.setDisable(false);
            statusLabel.setText("Loaded " + students.size() + " student(s).");
        });
        task.setOnFailed(event -> {
            refreshButton.setDisable(false);
            showError("Could not load students", task.getException());
        });
        executor.execute(task);
    }

    public void refreshFromScheduler() {
        if (!executor.isShutdown()) {
            loadStudents();
        }
    }

    public void shutdown() {
        executor.shutdownNow();
    }

    private void clearForm() {
        registrationNumberField.clear();
        firstNameField.clear();
        lastNameField.clear();
        programComboBox.getSelectionModel().selectFirst();
    }

    private void showError(String header, Throwable exception) {
        saveButton.disableProperty().unbind();
        saveButton.setDisable(false);
        refreshButton.setDisable(false);
        statusLabel.setText(header + ".");
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Database Error");
        alert.setHeaderText(header);
        alert.setContentText(exception == null ? "Unknown error." : exception.getMessage());
        alert.showAndWait();
    }

    private void bindSaveButton() {
        saveButton.disableProperty().unbind();
        saveButton.disableProperty().bind(
                registrationNumberField.textProperty().isEmpty()
                        .or(firstNameField.textProperty().isEmpty())
                        .or(lastNameField.textProperty().isEmpty())
                        .or(programComboBox.valueProperty().isNull()));
    }
}
