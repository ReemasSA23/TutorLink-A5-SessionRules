import static org.junit.jupiter.api.Assertions.*;
 
import java.time.LocalDateTime;
 
import org.junit.jupiter.api.Test;
 
class SessionRulesTest {
 
    @Test
    void cancelThreeHoursBeforeStart_isLate() {
        SessionRules rules = new SessionRules();
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
        LocalDateTime now = start.minusHours(3);
        boolean result = rules.isLateCancellation(now, start);
        assertTrue(result, "Cancelling 3 hours before start should be late");
    }
 
    @Test
    void cancelFiveHoursBeforeStart_isNotLate() {
        SessionRules rules = new SessionRules();
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
        LocalDateTime now = start.minusHours(5);
        boolean result = rules.isLateCancellation(now, start);
        assertFalse(result, "Cancelling 5 hours before start should not be late");
    }
 
    @Test
    void cancelExactly4h_isNotLate() {
        SessionRules rules = new SessionRules();
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
        LocalDateTime now = start.minusHours(4);
        boolean result = rules.isLateCancellation(now, start);
        assertFalse(result, "Cancelling exactly 4 hours before start should not be late");
    }
 
    @Test
    void cancel3h59m_isLate() {
        SessionRules rules = new SessionRules();
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
        LocalDateTime now = start.minusMinutes(239);
        boolean result = rules.isLateCancellation(now, start);
        assertTrue(result, "Cancelling 3h59m before start should be late");
    }
 
    @Test
    void cancelAfterStart_isLate() {
        SessionRules rules = new SessionRules();
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
        LocalDateTime now = start.plusMinutes(10);
        boolean result = rules.isLateCancellation(now, start);
        assertTrue(result, "Cancelling after the start should be late");
    }
}
 
