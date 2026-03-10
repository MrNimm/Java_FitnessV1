package model;


public class WorkoutEntry {
    private model.Exercise exercise;
    private int sets;
    private int reps;
    private double weight;

    public WorkoutEntry(model.Exercise exercise, int sets, int reps, double weight){
        this.exercise = exercise;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public model.Exercise getExercise() {
        return exercise;
    }

    public int getSets() {
        return sets;
    }

    public int getReps() {
        return reps;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString(){
        return exercise.getName() + " - Sets: " + sets + ", Reps: " + ", Weight: " + weight;
    }
}
