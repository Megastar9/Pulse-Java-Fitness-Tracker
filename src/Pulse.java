import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pulse implements ActionListener {
    private Tracker tracker = new Tracker();

    private JFrame frame = new JFrame("Pulse");

    private JComboBox<Activity> activityBox = new JComboBox<>(tracker.getActivities());

    private JComboBox<Integer> ratingBox = new JComboBox<>(new Integer[] { 1, 2, 3, 4, 5 });

    private JTextField minutesField = new JTextField(10);
    private JButton addButton = new JButton("Log Activity");
    private JLabel caloriesLabel = new JLabel("Estimated Calories: 0.0");

    private JTextArea historyArea = new JTextArea(8, 40);
    private JTextArea favoritesArea = new JTextArea(5, 40);

    private JTextField goalField = new JTextField(10);
    private JButton goalButton = new JButton("Set Goal");
    private JLabel goalLabel = new JLabel("No weekly goal set");
    private JProgressBar progressBar = new JProgressBar(0, 100);

    private double weeklyGoal = 0;

    public Pulse() {
        JPanel panel = new JPanel();

        // Activity input
        panel.add(new JLabel("Activity:"));
        panel.add(activityBox);

        panel.add(new JLabel("Minutes:"));
        panel.add(minutesField);

        panel.add(new JLabel("Enjoyment (1-5):"));
        panel.add(ratingBox);
        ratingBox.setSelectedItem(3);

        panel.add(addButton);
        panel.add(caloriesLabel);

        // Activity history
        panel.add(new JLabel("Today's Activities:"));
        historyArea.setEditable(false);
        panel.add(new JScrollPane(historyArea));

        // Favorite activities
        panel.add(new JLabel("Favorite Activities:"));
        favoritesArea.setEditable(false);
        panel.add(new JScrollPane(favoritesArea));

        // Weekly goal
        panel.add(new JLabel("Weekly Calorie Goal:"));
        panel.add(goalField);
        panel.add(goalButton);

        progressBar.setStringPainted(true);
        panel.add(goalLabel);
        panel.add(progressBar);

        addButton.addActionListener(this);
        goalButton.addActionListener(this);

        frame.add(panel);
        frame.setSize(650, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent event) {
        if (event.getSource() == addButton) {
            logActivity();
        } else if (event.getSource() == goalButton) {
            setGoal();
        }
    }

    private void logActivity() {
        try {
            int minutes = Integer.parseInt(minutesField.getText());

            if (minutes <= 0) {
                JOptionPane.showMessageDialog(frame,
                        "Enter positive minutes.");
                return;
            }

            Activity activity = (Activity) activityBox.getSelectedItem();
            int rating = (Integer) ratingBox.getSelectedItem();

            tracker.addActivity(activity, minutes, rating);

            caloriesLabel.setText(String.format(
                    "Estimated Calories: %.1f",
                    tracker.getTotalCalories()));

            historyArea.setText(tracker.getHistory());
            favoritesArea.setText(tracker.getFavorites());

            minutesField.setText("");
            updateProgress();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame,
                    "Enter a valid number.");
        }
    }

    private void setGoal() {
        try {
            double goal = Double.parseDouble(goalField.getText());

            if (!Double.isFinite(goal) || goal <= 0) {
                JOptionPane.showMessageDialog(frame,
                        "Enter a valid positive goal.");
                return;
            }

            weeklyGoal = goal;
            updateProgress();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame,
                    "Enter a valid goal.");
        }
    }

    private void updateProgress() {
        if (weeklyGoal == 0) {
            return;
        }

        double weeklyCalories = tracker.getWeeklyCalories();

        int percentage = (int) Math.min(100,
                (weeklyCalories / weeklyGoal) * 100);

        progressBar.setValue(percentage);

        goalLabel.setText(String.format(
                "%.1f / %.1f kcal",
                weeklyCalories, weeklyGoal));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Pulse());
    }
}