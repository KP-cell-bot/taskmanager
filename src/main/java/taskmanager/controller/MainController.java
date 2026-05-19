package taskmanager.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import taskmanager.model.Task;
import taskmanager.model.TaskManager;
import taskmanager.util.TaskFilter;

import java.io.IOException;

public class MainController {

    @FXML private TableView<Task> taskTable;
    @FXML private TableColumn<Task, String>   colTitle;
    @FXML private TableColumn<Task, String>   colPriority;
    @FXML private TableColumn<Task, String>   colStatus;
    @FXML private TableColumn<Task, String>   colDeadline;
    @FXML private ChoiceBox<String>           filterChoice;
    @FXML private Label                       statusBar;

    private final TaskManager taskManager = new TaskManager();

    @FXML
    public void initialize() {
        taskManager.loadFromFile();

        // Cell value factories
        colTitle.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getTitle()));
        colPriority.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getPriority().name()));
        colStatus.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getStatus().name()));
        colDeadline.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(
                        d.getValue().getDeadline() != null ? d.getValue().getDeadline().toString() : ""));

        // Row colour: red = overdue, green = completed
        taskTable.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(Task task, boolean empty) {
                super.updateItem(task, empty);
                updateStyle();
            }

            @Override
            public void updateSelected(boolean selected) {
                super.updateSelected(selected);
                updateStyle();
            }

            private void updateStyle() {
                Task task = getItem();
                if (task == null || isEmpty()) {
                    setStyle("");
                } else if (task.isCompleted()) {
                    setStyle(isSelected()
                        ? "-fx-background-color: #a8d5b5; -fx-text-fill: black;"
                        : "-fx-background-color: #d4edda; -fx-text-fill: black;");
                } else if (task.isOverdue()) {
                    setStyle(isSelected()
                        ? "-fx-background-color: #f0a8ae; -fx-text-fill: black;"
                        : "-fx-background-color: #f8d7da; -fx-text-fill: black;");
                } else {
                    setStyle(isSelected()
                        ? "-fx-background-color: #d0e8f8; -fx-text-fill: black;"
                        : "-fx-text-fill: black;");
                }
            }
        });

        // Filter options
        filterChoice.getItems().addAll(
                "All", "To Do", "In Progress", "Completed", "High Priority", "Overdue");
        filterChoice.setValue("All");

        taskTable.setItems(taskManager.getTasks());
        updateStatusBar();
    }

    @FXML
    public void applyFilter() {
        String filter = filterChoice.getValue();
        if (filter == null) return;

        switch (filter) {
            case "Completed"    -> taskTable.setItems(TaskFilter.filterCompleted(taskManager));
            case "In Progress"  -> taskTable.setItems(TaskFilter.filterInProgress(taskManager));
            case "To Do"        -> taskTable.setItems(TaskFilter.filterToDo(taskManager));
            case "High Priority"-> taskTable.setItems(TaskFilter.filterHighPriority(taskManager));
            case "Overdue"      -> taskTable.setItems(TaskFilter.filterOverdue(taskManager));
            default             -> taskTable.setItems(taskManager.getTasks());
        }
        updateStatusBar();
    }

    @FXML
    public void openAddTaskWindow() {
        openTaskWindow(null);
    }

    @FXML
    public void deleteSelectedTask() {
        Task selected = taskTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("No task selected", "Please select a task to delete.");
            return;
        }
        taskManager.deleteTask(selected);
        taskTable.setItems(taskManager.getTasks());
        filterChoice.setValue("All");
        updateStatusBar();
    }

    @FXML
    public void editSelectedTask() {
        Task selected = taskTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("No task selected", "Please select a task to edit.");
            return;
        }
        openTaskWindow(selected);
    }

    @FXML
    public void openStatsWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/taskmanager/view/StatsWindow.fxml"));
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Statistics");

            StatsWindowController ctrl = loader.getController();
            ctrl.setTaskManager(taskManager);   // triggers refresh() automatically

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // --- Helpers ---

    private void openTaskWindow(Task taskToEdit) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/taskmanager/view/TaskWindow.fxml"));
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));
            stage.setTitle(taskToEdit == null ? "Add Task" : "Edit Task");

            TaskWindowController ctrl = loader.getController();
            ctrl.setTaskManager(taskManager);
            if (taskToEdit != null) ctrl.loadTask(taskToEdit);

            stage.showAndWait();

            taskTable.setItems(taskManager.getTasks());
            filterChoice.setValue("All");
            taskTable.refresh();
            updateStatusBar();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void updateStatusBar() {
        int total = taskManager.getTasks().size();
        long done  = taskManager.getTasks().stream().filter(Task::isCompleted).count();
        long over  = taskManager.getTasks().stream().filter(Task::isOverdue).count();
        statusBar.setText(
                "Total: " + total + "  |  Completed: " + done + "  |  Overdue: " + over);
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
