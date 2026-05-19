package taskmanager;

import org.junit.jupiter.api.Test;
import taskmanager.model.Priority;
import taskmanager.model.Status;
import taskmanager.model.Task;
import taskmanager.util.StatsCalculator;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StatsCalculatorTest {

    @Test
    void testCompletionRate_half() {
        Task t1 = new Task("A", "", Priority.LOW, Status.COMPLETED, LocalDate.now());
        Task t2 = new Task("B", "", Priority.LOW, Status.TO_DO,     LocalDate.now());

        double rate = StatsCalculator.completionRate(List.of(t1, t2));
        assertEquals(50.0, rate);
    }

    @Test
    void testCompletionRate_empty() {
        assertEquals(0.0, StatsCalculator.completionRate(List.of()));
    }

    @Test
    void testAverageAge() {
        Task t1 = new Task("A", "", Priority.LOW, Status.TO_DO, LocalDate.now().minusDays(4));
        Task t2 = new Task("B", "", Priority.LOW, Status.TO_DO, LocalDate.now().minusDays(6));

        double avg = StatsCalculator.averageAge(List.of(t1, t2));
        assertEquals(5.0, avg);
    }

    @Test
    void testOverdueCount() {
        Task overdue    = new Task("X", "", Priority.HIGH, Status.TO_DO,
                LocalDate.now().minusDays(1));
        Task notOverdue = new Task("Y", "", Priority.LOW,  Status.COMPLETED,
                LocalDate.now().minusDays(1));
        Task future     = new Task("Z", "", Priority.LOW,  Status.TO_DO,
                LocalDate.now().plusDays(5));

        assertEquals(1, StatsCalculator.overdueCount(List.of(overdue, notOverdue, future)));
    }
}
