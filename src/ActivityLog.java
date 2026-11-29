import java.time.LocalDate;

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
}
