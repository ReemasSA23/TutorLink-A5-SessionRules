import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
public class B02Test {
	@Test
	   void unverifiedSubject_isRejected() {
	       SessionRules rules = new SessionRules();
	       Set<String> verified = new HashSet<>(Arrays.asList("Math"));
	       RuleViolationException error = assertThrows(RuleViolationException.class,
	               () -> rules.checkTutorVerified(verified, "Physics"));
	       assertEquals("TUTOR_NOT_VERIFIED", error.getCode());
	   }
	   @Test
	   void verifiedSubject_isAccepted() {
	       SessionRules rules = new SessionRules();
	       Set<String> verified = new HashSet<>(Arrays.asList("Math", "Physics"));
	       assertDoesNotThrow(() -> rules.checkTutorVerified(verified, "Math"));
	   }
	   @Test
	   void subjectMatch_ignoresCase() {
	       SessionRules rules = new SessionRules();
	       Set<String> verified = new HashSet<>(Arrays.asList("Math"));
	       assertDoesNotThrow(() -> rules.checkTutorVerified(verified, "math"));
	       assertDoesNotThrow(() -> rules.checkTutorVerified(verified, "MATH"));
	   }
	   @Test
	   void emptySubject_throwsIllegalArgument() {
	       SessionRules rules = new SessionRules();
	       Set<String> verified = new HashSet<>(Arrays.asList("Math"));
	       assertThrows(IllegalArgumentException.class,
	               () -> rules.checkTutorVerified(verified, ""));
	   }
	   @Test
	   void nullSubject_throwsIllegalArgument() {
	       SessionRules rules = new SessionRules();
	       Set<String> verified = new HashSet<>(Arrays.asList("Math"));
	       assertThrows(IllegalArgumentException.class,
	               () -> rules.checkTutorVerified(verified, null));
	   }
	   @Test
	   void largeVerifiedSet_isVerifiedCorrectly() {
	       SessionRules rules = new SessionRules();
	       Set<String> verified = new HashSet<>();
	       for (int i = 0; i < 1000; i++) {
	           verified.add("Subject" + i);
	       }
	       assertDoesNotThrow(() -> rules.checkTutorVerified(verified, "Subject500"));
	   }
}
