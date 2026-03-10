package service;

import model.Exercise;
import model.Workout;

import java.util.ArrayList;
import java.util.List;


public class FitnessService {
    private List<Exercise> exercises;
    private List<Workout> workouts;

    public FitnessService() {
        exercises = new ArrayList<>();
        workouts = new ArrayList<>();
    }

    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public void addWorkout(Workout workout) {
        workouts.add(workout);
    }

    public List<Workout> getWorkouts() {
        return workouts;
    }

}
