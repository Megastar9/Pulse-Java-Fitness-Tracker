/** Represents an activity and its estimated calories per minute. */
public class Activity {
    private String name;
    private double caloriesPerMinute;

    public Activity(String name, double caloriesPerMinute) {
        this.name = name;
        this.caloriesPerMinute = caloriesPerMinute;
    }

    public String getName() {
        return name;
    }

    public double getCaloriesPerMinue() {
        return caloriesPerMinute;
    }

    public double calculateCalories(int minutes) {
        return minutes * caloriesPerMinute;
    }

    // This is the name displayed in the GUI's dropdown menu.
    public String toString() {
        return name;
    }
}
