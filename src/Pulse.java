import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** The Swing interface for Pulse. */
public class Pulse implements ActionListener {
    private Tracker tracker = new Tracker();

    private JFrame frame = new JFrame("Pulse - Activity Tracker");
    private JComboBox<Activity> activityBox = new JComboBox<>(tracker.getActivities());
    private JTextField minutesField = new JTextField();
    private JComboBox<Integer> ratingBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
    private JButton addButton = new JButton("Log Activity");
    private JLabel caloriesLabel = new JLabel("Today's estimated calories: 0.0 kcal");
    private JTextArea historyArea = new JTextArea();
    private JTextArea favoritesArea = new JTextArea();

    public Pulse() {
        frame.setSize(760, 470);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JPanel header = new JPanel(new GridLayout(3, 1));
        JLabel title = new JLabel("PULSE");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(new Color(18, 110, 104));
        caloriesLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.add(title);
        header.add(caloriesLabel);
        header.add(new JLabel("Estimates use a 70 kg reference adult, not personal measurements."));
        main.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Log an activity"));
        form.add(new JLabel("Activity"));
        form.add(new JLabel("Minutes"));
        form.add(new JLabel("Enjoyment (1-5)"));
        form.add(new JLabel(""));
        form.add(activityBox);
        form.add(minutesField);
        form.add(ratingBox);
        form.add(addButton);
        main.add(form, BorderLayout.SOUTH);

        historyArea.setEditable(false);
        favoritesArea.setEditable(false);
        JScrollPane historyPane = new JScrollPane(historyArea);
        JScrollPane favoritesPane = new JScrollPane(favoritesArea);
        historyPane.setBorder(BorderFactory.createTitledBorder("Today's activities"));
        favoritesPane.setBorder(BorderFactory.createTitledBorder("Today's favorites"));

        JPanel dashboard = new JPanel(new GridLayout(1, 2, 10, 0));
        dashboard.add(historyPane);
        dashboard.add(favoritesPane);
        main.add(dashboard, BorderLayout.CENTER);

        addButton.addActionListener(this);
        ratingBox.setSelectedItem(3);
        frame.setContentPane(main);
        refreshDashboard();
        frame.setVisible(true);

        // Refresh each minute so the dashboard resets when the date changes.
        Timer timer = new Timer(60000, this);
        timer.start();
    }

    public void actionPerformed(ActionEvent event) {
        if (event.getSource() == addButton) {
            logActivity();
        } else {
            refreshDashboard();
        }
    }

    private void logActivity() {
        int minutes;

        try {
            minutes = Integer.parseInt(minutesField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Enter a whole number of minutes.");
            return;
        }

        if (minutes <= 0) {
            JOptionPane.showMessageDialog(frame, "Minutes must be greater than zero.");
            return;
        }

        Activity activity = (Activity) activityBox.getSelectedItem();
        int rating = (Integer) ratingBox.getSelectedItem();

        tracker.addActivity(activity, minutes, rating);
        refreshDashboard();
        minutesField.setText("");
    }

    private void refreshDashboard() {
        caloriesLabel.setText(String.format("Today's estimated calories: %.1f kcal",
                tracker.getTotalCalories()));
        historyArea.setText(tracker.getHistory());
        favoritesArea.setText(tracker.getFavorites());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Pulse();
            }
        });
    }
}
