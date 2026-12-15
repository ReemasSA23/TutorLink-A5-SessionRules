
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class WeeklyLimitTest {

	private SessionRules rules;

	@BeforeEach
	public void setUp() {
		rules = new SessionRules();
	}

	@Test
	public void rejectsAboveWeeklyLimit() {

		RuleViolationException ex = assertThrows(RuleViolationException.class, () -> rules.checkWeeklyLimit(240, 61));

		assertEquals("WEEKLY_LIMIT_EXCEEDED", ex.getCode());
	}

	@Test
	public void allowsBelowWeeklyLimit() {

		assertDoesNotThrow(() -> rules.checkWeeklyLimit(240, 59));

	}

	@Test
	public void allowsExactweeklyLimit() {

		assertDoesNotThrow(() -> rules.checkWeeklyLimit(240, 60));

	}
	
	@Test 
	public void rejectsNegtiveMinutes() {
		assertThrows(IllegalArgumentException.class,() -> rules.checkWeeklyLimit(-1, 60));
	}
@Test 
public void allowsFirstBooking() {
	assertDoesNotThrow(() -> rules.checkWeeklyLimit(0,120));
}
}