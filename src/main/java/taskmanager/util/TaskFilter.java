package taskmanager.util;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import taskmanager.model.Priority;
import taskmanager.model.Status;
import taskmanager.model.Task;
import taskmanager.model.TaskManager;

public class TaskFilter {

    public static ObservableList<Task> filterAll(TaskManager tm) {
        return tm.getTasks();
    }

    public static ObservableList<Task> filterCompleted(TaskManager tm) {
        return FXCollections.observableArrayList(
                tm.getTasks().filtered(t -> t.getStatus() == Status.COMPLETED)
        );
    }

    public static ObservableList<Task> filterInProgress(TaskManager tm) {
        return FXCollections.observableArrayList(
                tm.getTasks().filtered(t -> t.getStatus() == Status.IN_PROGRESS)
        );
    }

    public static ObservableList<Task> filterToDo(TaskManager tm) {
        return FXCollections.observableArrayList(
                tm.getTasks().filtered(t -> t.getStatus() == Status.TO_DO)
        );
    }

    public static ObservableList<Task> filterHighPriority(TaskManager tm) {
        return FXCollections.observableArrayList(
                tm.getTasks().filtered(t -> t.getPriority() == Priority.HIGH)
        );
    }

    public static ObservableList<Task> filterOverdue(TaskManager tm) {
        return FXCollections.observableArrayList(
                tm.getTasks().filtered(Task::isOverdue)
        );
    }
}
