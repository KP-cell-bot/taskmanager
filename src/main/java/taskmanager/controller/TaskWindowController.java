package taskmanager.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import taskmanager.model.*;

import java.time.LocalDate;

public class TaskWindowController {

    @FXML private TextField         titleField;
    @FXML private TextArea          descField;
    @FXML private ChoiceBox<Priority> priorityChoice;
    @FXML private ChoiceBox<Status>   statusChoice;
    @FXML private DatePicker        deadlinePicker;
    @FXML private TextField         tagsField;
    @FXML private Label             errorLabel;

    private TaskManager taskManager;
    private Task        editingTask;   // null = add mode, non-null = edit mode

    public void setTaskManager(TaskManager tm) {
        this.taskManager = tm;
    }

    /** Pre-fill form when editing an existing task */
    public void loadTask(Task task) {
        this.editingTask = task;
        titleField.setText(task.getTitle());
        descField.setText(task.getDescription());
        priorityChoice.setValue(task.getPriority());
        statusChoice.setValue(task.getStatus());
        deadlinePicker.setValue(task.getDeadline());

        if (!task.getTags().isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < task.getTags().size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(task.getTags().get(i).getName());
            }
            tagsField.setText(sb.toString());
        }
    }

    @FXML
    public void initialize() {
        priorityChoice.getItems().addAll(Priority.values());
        statusChoice.getItems().addAll(Status.values());

        // Default values for new task
        priorityChoice.setValue(Priority.MEDIUM);
        statusChoice.setValue(Status.TO_DO);
        deadlinePicker.setValue(LocalDate.now().plusDays(7));
    }

    @FXML
    public void saveTask() {
        errorLabel.setText("");

        // Validate
        if (titleField.getText().isBlank()) {
            errorLabel.setText("Title cannot be empty!");
            return;
        }
        if (deadlinePicker.getValue() == null) {
            errorLabel.setText("Please select a deadline.");
            return;
        }
        if (priorityChoice.getValue() == null) {
            errorLabel.setText("Please select a priority.");
            return;
        }
        if (statusChoice.getValue() == null) {
            errorLabel.setText("Please select a status.");
            return;
        }

        if (editingTask == null) {
            // --- Add mode ---
            Task t = new Task(
                    titleField.getText().trim(),
                    descField.getText().trim(),
                    priorityChoice.getValue(),
                    statusChoice.getValue(),
                    deadlinePicker.getValue()
            );
            addTagsToTask(t);
            taskManager.addTask(t);
        } else {
            // --- Edit mode ---
            editingTask.setTitle(titleField.getText().trim());
            editingTask.setDescription(descField.getText().trim());
            editingTask.setPriority(priorityChoice.getValue());
            editingTask.setStatus(statusChoice.getValue());
            editingTask.setDeadline(deadlinePicker.getValue());
            editingTask.getTags().clear();
            addTagsToTask(editingTask);
            taskManager.updateTask(editingTask);
        }

        titleField.getScene().getWindow().hide();
    }

    @FXML
    public void cancel() {
        titleField.getScene().getWindow().hide();
    }

    private void addTagsToTask(Task t) {
        String raw = tagsField.getText();
        if (raw != null && !raw.isBlank()) {
            for (String tag : raw.split(",")) {
                String trimmed = tag.trim();
                if (!trimmed.isEmpty()) t.addTag(new Tag(trimmed));
            }
        }
    }
}
