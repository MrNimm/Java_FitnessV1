package util;

import model.Exercise;
import service.FitnessService;
import java.io.*;
import java.util.List;



public class DataManager {

    private static final String EXERCISE_FILE = "exercises.txt";

    public static void saveExercises(FitnessService service) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(EXERCISE_FILE))) {

            List<Exercise> exercises = service.getExercises();

            for (Exercise e : exercises) {
                writer.println(e.getName() + "," + e.getMuscleGroup());
            }
        } catch (IOException e){
            System.out.println("Error saving exercises.txt file");
        }
    }

    public static void loadExercises(FitnessService service) {

        File file = new File(EXERCISE_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                String name = parts[0];
                String muscle = parts[1];

                service.addExercise(new Exercise(name, muscle));
            }
        } catch (IOException e){
            System.out.println("Error loading exercises.txt file");
        }
    }
}
