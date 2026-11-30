# Pulse - Java Fitness Tracker

A Java-based fitness tracker that logs recreational activities, estimates calories burned, and tracks weekly goals and favorite activities.

## The Problem

Many fitness tracking applications have features that can make them unnecessarily complicated. I wanted to create a simpler application where users could easily track their physical activity.

## How It Works

Pulse uses four Java classes that work together to display user-inputted workout information through a graphical user interface.

- **Pulse.java:** Handles the GUI and user input.
- **Activity.java:** Stores activity names and estimated calories burned per minute.
- **ActivityLog.java:** Stores completed activities, including their duration, date, and enjoyment rating.
- **Tracker.java:** Manages activity history, calculates calorie totals, tracks weekly progress, and ranks favorite activities.

![Pulse System Diagram](https://drive.google.com/file/d/19n7hGiiIf0HOpdGLTafqSH6MSpwZhntG/view?usp=sharing)

## Tech Stack

- **Language:** Java
- **Libraries:** Java Swing, AWT, Java Collections, Java Time
- **Development tools:** Visual Studio Code, Git, GitHub
- **Data storage:** ArrayList (in-memory storage)

## Setup Instructions

### Prerequisites

- Java Development Kit (JDK) 20 or newer
- Git

Check that Java is installed:

```bash
java -version
javac -version
```

### Installation and Execution

1. Clone the repository:

```bash
git clone https://github.com/Megastar9/Pulse-Java-Fitness-Tracker.git
```

2. Navigate to the source folder:

```bash
cd Pulse-Java-Fitness-Tracker/src
```

3. Compile all Java classes:

```bash
javac *.java
```

4. Run the program:

```bash
java Pulse
```

The GUI should open automatically.

### Example Input and Output

example input:

- activity: Basketball
- duration: 30 minutes
- enjoyment rating: 5/5

Example output:

- Estimated calories burned: 276.0 kcal
- Activity history: Basketball | 30 min | 276.0 kcal | 5/5
- Favorite activity: Basketball - 5.0/5

The program also updates the weekly progress bar whenever a new activity is logged and a goal has been set.

## Roadmap

### Completed

- [x] Create the Activity class.
- [x] Implement calorie calculations for eight recreational activities.
- [x] Create the ActivityLog class.
- [x] Store completed activities using an ArrayList.
- [x] Implement daily calorie tracking.
- [x] Create a working Java Swing GUI.
- [x] Implement weekly calorie tracking.
- [x] Add weekly goals and a progress bar.
- [x] Implement activity enjoyment ratings.
- [x] Rank favorite activities by average rating.
- [x] Add input validation.

### Future Improvements

- [ ] Save activity history between sessions.
- [ ] Add graphs to visualize activity trends.
- [ ] Improve the GUI design.
- [ ] Add monthly and yearly activity summaries.
- [ ] Expand the selection of recreational activities.

## Current Limitations

Activity history and weekly goals reset when the application closes because data is currently stored in memory.

## References

2024 Adult Compendium of Physical Activities:

https://pacompendium.com/adult-compendium/

## Demo

[Watch the Pulse video walkthrough](https://drive.google.com/file/d/10wtvNnHRncLb8svrmju8RtAanCNnduyd/view?usp=sharing)
