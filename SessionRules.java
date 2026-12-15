import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public class SessionRules {

    private int minNoticeMinutes = 120;

    public boolean isLateCancellation(LocalDateTime now, LocalDateTime start) {
        return false;
    }

    public void validateDuration(int minutes) {
    }

    public void checkNotice(LocalDateTime now, LocalDateTime start) {
        long minutesLeft = Duration.between(now, start).toMinutes();
        if (minutesLeft < minNoticeMinutes) {
            throw new RuleViolationException("TOO_LATE", "the session is too soon");
        }
    }

    public void checkWeeklyLimit(int bookedMinutes, int newMinutes) {
    }

    public void checkTutorVerified(Set<String> verifiedSubjects, String subject) {
    }

    public void checkNoOverlap(List<Slot> confirmed, LocalDateTime newStart, LocalDateTime newEnd) {
    }

    public static final class Slot {
        private final LocalDateTime start;
        private final LocalDateTime end;

        public Slot(LocalDateTime start, LocalDateTime end) {
            this.start = start;
            this.end = end;
        }

        public LocalDateTime start() {
            return start;
        }

        public LocalDateTime end() {
            return end;
        }
    }
}
