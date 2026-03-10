import java.util.List;
import java.util.Scanner;

import model.Exercise;
import model.Workout;
import model.WorkoutEntry;
import service.FitnessService;


public class FitnessApp {
    Scanner scanner;
    boolean running;
    FitnessService fitnessService;

    public FitnessApp() {
        scanner = new Scanner(System.in);
        running = true;
        fitnessService = new FitnessService();

        util.DataManager.loadExercises(fitnessService);

    }

    // Welcome msg

    public void start() {
        System.out.println("Welcome to Fitness Tracker Program!");

        while (running) {
            displayMenu();
            int choice = getMenueChoice();
            handleChoice(choice);

        }
        System.out.println("Saving data...");

        util.DataManager.saveExercises(fitnessService);

        System.out.println(" Exiting Fitness Tracker Program. STAY STRONG!");
        scanner.close();

    }
    // Display el menu of opening variety
    private void displayMenu() {
        System.out.println("\nMain Menu: ");
        System.out.println("1. Add Exercise");
        System.out.println("2. View Exercise");
        System.out.println("3. Create Workout");
        System.out.println("4. View Workout");
        System.out.println("5. Add Exercise to Workout");
        System.out.println("6. Exit");
        System.out.println("Enter your choice: ");
    }

    //menu choice
    private int getMenueChoice() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a number: ");
            scanner.next();
        }
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    // Handling the choices
    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                System.out.println("Add Exercise");
                addExercise();
                break;
            case 2:
                System.out.println("View Exercise");
                viewExercises();
                break;
            case 3:
                System.out.println("Create Workout");
                createWorkout();
                break;
            case 4:
                System.out.println("View Workout");
                viewWorkouts();
                break;
            case 5:
                System.out.println("Add Exercise to Workout");
                addExerciseToWorkout();
            case 6:
                running = false;
                break;
            default:
                System.out.println("Invalid choice. Try again.");

        }
    }

    private int getMenuChoice() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }

        int choice = scanner.nextInt();
        scanner.nextLine(); // clear newline
        return choice;
    }

    private void addExercise(){
        System.out.println("\n=== Add Exercise ===");

        System.out.print("Enter exercise name: ");
        String name = scanner.nextLine();

        System.out.print("Enter muscle group: ");
        String muscleGroup = scanner.nextLine();

        Exercise exercise = new Exercise(name, muscleGroup);
        fitnessService.addExercise(exercise);

        System.out.println("Exercise added successfully.");
    }

    private void viewExercises() {
        System.out.println("\n=== Exercise List ===");

        List<Exercise> exercises = fitnessService.getExercises();

        if (exercises.isEmpty()) {
            System.out.println("No exercises have been added yet.");
            return;
        }

        for (int i = 0; i < exercises.size(); i++) {
            System.out.println((i + 1) + ". " + exercises.get(i));
        }
    }

    private void createWorkout() {
        System.out.println("\n=== Create Workout ===");

        System.out.print("Enter workout name: ");
        String workoutName = scanner.nextLine();

        Workout workout = new Workout(workoutName);
        fitnessService.addWorkout(workout);

        System.out.println("Workout created successfully.");
    }

    private void viewWorkouts() {
        System.out.println("\n=== Workout List ===");

        List<Workout> workouts = fitnessService.getWorkouts();

        if (workouts.isEmpty()) {
            System.out.println("No workouts have been created yet.");
            return;
        }

        for (int i = 0; i < workouts.size(); i++) {
            System.out.println((i + 1) + ". " + workouts.get(i));
        }
    }
    private void addExerciseToWorkout() {
        System.out.println("\n=== Add Exercise to Workout ===");

        List<Workout> workouts = fitnessService.getWorkouts();
        List<Exercise> exercises = fitnessService.getExercises();

        if (workouts.isEmpty()) {
            System.out.println("No workouts available. Please create a workout first.");
            return;
        }

        if (exercises.isEmpty()) {
            System.out.println("No exercises available. Please add exercises first.");
            return;
        }

        System.out.println("\nSelect a workout:");
        for (int i = 0; i < workouts.size(); i++) {
            System.out.println((i + 1) + ". " + workouts.get(i).getWorkoutName());
        }
        System.out.print("Enter workout number: ");
        int workoutChoice = getMenuChoice();

        if (workoutChoice < 1 || workoutChoice > workouts.size()) {
            System.out.println("Invalid workout selection.");
            return;
        }

        Workout selectedWorkout = workouts.get(workoutChoice - 1);

        System.out.println("\nSelect an exercise:");
        for (int i = 0; i < exercises.size(); i++) {
            System.out.println((i + 1) + ". " + exercises.get(i));
        }
        System.out.print("Enter exercise number: ");
        int exerciseChoice = getMenuChoice();

        if (exerciseChoice < 1 || exerciseChoice > exercises.size()) {
            System.out.println("Invalid exercise selection.");
            return;
        }

        Exercise selectedExercise = exercises.get(exerciseChoice - 1);

        System.out.print("Enter number of sets: ");
        int sets = getMenuChoice();

        System.out.print("Enter number of reps: ");
        int reps = getMenuChoice();

        System.out.print("Enter weight used: ");
        double weight = getDoubleInput();

        WorkoutEntry entry = new WorkoutEntry(selectedExercise, sets, reps, weight);
        selectedWorkout.addEntry(entry);

        System.out.println("Exercise added to workout successfully.");
    }

    private double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }

        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

}
