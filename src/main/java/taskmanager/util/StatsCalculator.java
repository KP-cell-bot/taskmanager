package taskmanager.util;

import taskmanager.model.Status;
import taskmanager.model.Task;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class StatsCalculator {

    /** Percentage of tasks with status COMPLETED */
    public static double completionRate(List<Task> tasks) {
        if (tasks.isEmpty()) return 0.0;
        long completed = tasks.stream()
                .filter(Task::isCompleted)
                .count();
        return (completed * 100.0) / tasks.size();
    }

    /** Average number of days between deadline and today (positive = overdue) */
    public static double averageAge(List<Task> tasks) {
        if (tasks.isEmpty()) return 0.0;
        return tasks.stream()
                .mapToLong(t -> ChronoUnit.DAYS.between(t.getDeadline(), LocalDate.now()))
                .average()
                .orElse(0.0);
    }

    /** Number of overdue (not completed, past deadline) tasks */
    public static long overdueCount(List<Task> tasks) {
        return tasks.stream()
                .filter(Task::isOverdue)
                .count();
    }

    /** Number of tasks per status */
    public static long countByStatus(List<Task> tasks, Status status) {
        return tasks.stream()
                .filter(t -> t.getStatus() == status)
                .count();
    }
}
