import java.time.LocalDate;
import java.time.DayOfWeek;

/** Represents one completed activity. */
public class ActivityLog {
    private Activity activity;
    private int minutes;
    private int rating;
    private LocalDate date;

    public ActivityLog(Activity activity, int minutes, int rating) {
        this.activity = activity;
        this.minutes = minutes;
        this.rating = rating;
        this.date = LocalDate.now();
    }

    public Activity getActivity() {
        return activity;
    }

    public int getMinutes() {
        return minutes;
    }

    public int getRating() {
        return rating;
    }

    public boolean isToday() {
        return date.equals(LocalDate.now());
    }

    public double getCaloriesBurned() {
        return activity.calculateCalories(minutes);
    }

    public boolean isThisWeek() {
        LocalDate today = LocalDate.now();
        LocalDate monday = today.with(DayOfWeek.MONDAY);
        LocalDate sunday = monday.plusDays(6);

        return !date.isBefore(monday) && !date.isAfter(sunday);
    }
}
