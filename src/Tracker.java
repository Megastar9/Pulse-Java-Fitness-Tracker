import java.util.ArrayList;

// Stores activity objects and calculates daily statistics
public class Tracker {
    // Rounded estimates for a person who weighs 70kg
    private Activity[] activities = {
            new Activity("Swimming", 7.4),
            new Activity("Walking", 4.7),
            new Activity("Running", 11.4),
            new Activity("Basketball", 9.2),
            new Activity("Weightlifting", 4.3),
            new Activity("Soccer", 8.6),
            new Activity("Tennis", 8.3),
            new Activity("Jogging", 9.2)
    };

    private ArrayList<ActivityLog> logs = new ArrayList<>();

    public Activity[] getActivities() {
        return activities;
    }

    // Method to add new activities.
    public void addActivity(Activity activity, int minutes, int rating) {
        logs.add(new ActivityLog(activity, minutes, rating));
    }

    public double getTotalCalories() {
        double total = 0;

        for (ActivityLog log : logs) {
            if (log.isToday()) {
                total += log.getCaloriesBurned();
            }
        }

        return total;
    }

    // Method to return the previous activites and formatting them.
    public String getHistory() {
        String history = "";

        for (ActivityLog log : logs) {
            if (log.isToday()) {
                history += log.getActivity().getName() + " | "
                        + log.getMinutes() + " min | "
                        + String.format("%.1f", log.getCaloriesBurned()) + " kcal | "
                        + log.getRating() + "/5\n";
            }
        }

        if (history.isEmpty()) {
            return "No activities logged today.";
        }
        return history;
    }

    // Calculate the average rating for one activity today.
    public double getAverageRating(Activity activity) {
        int sum = 0;
        int count = 0;

        for (ActivityLog log : logs) {
            if (log.isToday() && log.getActivity() == activity) {
                sum += log.getRating();
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return (double) sum / count;
    }

    // Rank completed activities from highest to lowest average rating.
    public String getFavorites() {
        Activity[] ranked = activities.clone();

        for (int i = 0; i < ranked.length; i++) {
            for (int j = i + 1; j < ranked.length; j++) {
                if (getAverageRating(ranked[j]) > getAverageRating(ranked[i])) {
                    Activity temp = ranked[i];
                    ranked[i] = ranked[j];
                    ranked[j] = temp;
                }
            }
        }

        String favorites = "";
        int rank = 1;

        for (Activity activity : ranked) {
            double rating = getAverageRating(activity);
            if (rating > 0) {
                favorites += rank + ". " + activity.getName() + " - "
                        + String.format("%.1f", rating) + "/5\n";
                rank++;
            }
        }

        if (favorites.isEmpty()) {
            return "Rate an activity to see your favorites.";
        }
        return favorites;
    }

    // Return the weekly calories burned.
    public double getWeeklyCalories() {
        double total = 0;

        for (ActivityLog log : logs) {
            if (log.isThisWeek()) {
                total += log.getCaloriesBurned();
            }
        }

        return total;
    }
}
