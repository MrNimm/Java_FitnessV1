package model;

import java.util.ArrayList;
import java.util.List;

public class Workout {
    private String WorkoutName;
    private List<model.WorkoutEntry> entries;

    public Workout(String workoutName) {
        this.WorkoutName = workoutName;
        this.entries = new ArrayList<>();
    }

    public void addEntry(model.WorkoutEntry entry) {
        entries.add(entry);
    }

    public String getWorkoutName() {
        return WorkoutName;
    }

    public List<model.WorkoutEntry> get() {
        return entries;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Workout: ").append(WorkoutName).append("\n");

        if (entries.isEmpty()) {
            sb.append("No exercises logged yet.\n");
        } else {
            for (model.WorkoutEntry entry : entries) {
                sb.append("- ").append(entry).append("\n");
            }
        }
        return sb.toString();
    }

}
