package taskmanager;

import org.junit.jupiter.api.Test;
import taskmanager.model.Priority;
import taskmanager.model.Status;
import taskmanager.model.Task;
import taskmanager.model.TaskManager;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TaskManagerTest {

    @Test
    void testAddTask() {
        TaskManager tm = new TaskManager();
        Task t = new Task("Test", "Desc", Priority.MEDIUM, Status.TO_DO, LocalDate.now());

        tm.addTask(t);

        assertEquals(1, tm.getTasks().size());
        assertEquals("Test", tm.getTasks().get(0).getTitle());
    }

    @Test
    void testDeleteTask() {
        TaskManager tm = new TaskManager();
        Task t = new Task("Test", "Desc", Priority.HIGH, Status.TO_DO, LocalDate.now());

        tm.addTask(t);
        tm.deleteTask(t);

        assertEquals(0, tm.getTasks().size());
    }

    @Test
    void testIsCompleted() {
        Task t = new Task("T", "", Priority.LOW, Status.COMPLETED, LocalDate.now());
        assertTrue(t.isCompleted());
    }

    @Test
    void testIsOverdue() {
        Task t = new Task("T", "", Priority.LOW, Status.TO_DO,
                LocalDate.now().minusDays(1));
        assertTrue(t.isOverdue());
    }
}
