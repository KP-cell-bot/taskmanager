package taskmanager.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import taskmanager.model.Status;
import taskmanager.model.TaskManager;
import taskmanager.util.StatsCalculator;

public class StatsWindowController {

    @FXML private Label completionLabel;
    @FXML private Label avgAgeLabel;
    @FXML private Label overdueLabel;
    @FXML private Label todoLabel;
    @FXML private Label inProgressLabel;
    @FXML private Label completedLabel;

    private TaskManager taskManager;

    public void setTaskManager(TaskManager tm) {
        this.taskManager = tm;
        refresh();
    }

    @FXML
    public void refresh() {
        if (taskManager == null) return;

        var tasks = taskManager.getTasks();

        completionLabel.setText(String.format("%.1f %%",
                StatsCalculator.completionRate(tasks)));
        avgAgeLabel.setText(String.format("%.1f days",
                StatsCalculator.averageAge(tasks)));
        overdueLabel.setText(String.valueOf(
                StatsCalculator.overdueCount(tasks)));
        todoLabel.setText(String.valueOf(
                StatsCalculator.countByStatus(tasks, Status.TO_DO)));
        inProgressLabel.setText(String.valueOf(
                StatsCalculator.countByStatus(tasks, Status.IN_PROGRESS)));
        completedLabel.setText(String.valueOf(
                StatsCalculator.countByStatus(tasks, Status.COMPLETED)));
    }

    @FXML
    public void initialize() {
        // populated in refresh() after taskManager is injected
    }
}
