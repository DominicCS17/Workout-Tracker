import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class WorkoutManager {
    private ArrayList<Workout> workouts;

    public WorkoutManager() {
        workouts = new ArrayList<Workout>();
    }

    public WorkoutManager(ArrayList<Workout> workouts) {
        this.workouts = workouts;
    }

    public void addWorkout(String exerciseName, int sets, int reps, int minutes) {
        double caloriesBurned = FitnessCalculator.estimateCaloriesBurned(exerciseName, minutes);
        Workout workout = new Workout(exerciseName, sets, reps, minutes, caloriesBurned);
        workouts.add(workout);
    }

    public ArrayList<Workout> getWorkouts() {
        return workouts;
    }

    public ArrayList<Workout> searchByExerciseName(String exerciseName) {
        ArrayList<Workout> matches = new ArrayList<Workout>();
        String searchText = exerciseName.toLowerCase();

        for (Workout workout : workouts) {
            if (workout.getExerciseName().toLowerCase().contains(searchText)) {
                matches.add(workout);
            }
        }

        return matches;
    }

    public int calculateTotalReps() {
        int total = 0;

        for (Workout workout : workouts) {
            total += workout.getTotalReps();
        }

        return total;
    }

    public int calculateTotalMinutes() {
        int total = 0;

        for (Workout workout : workouts) {
            total += workout.getMinutes();
        }

        return total;
    }

    public double calculateTotalCalories() {
        double total = 0.0;

        for (Workout workout : workouts) {
            total += workout.getCaloriesBurned();
        }

        return total;
    }

    public double calculateAverageCalories() {
        if (workouts.size() == 0) {
            return 0.0;
        }

        return calculateTotalCalories() / workouts.size();
    }

    public Workout findHighestCalorieWorkout() {
        Workout highest = null;

        for (Workout workout : workouts) {
            if (highest == null || workout.getCaloriesBurned() > highest.getCaloriesBurned()) {
                highest = workout;
            }
        }

        return highest;
    }

    public void saveWorkouts(String path) throws IOException {
        File file = new File(path);
        File folder = file.getParentFile();

        if (folder != null && !folder.exists()) {
            folder.mkdirs();
        }

        // Each workout is written as one line so it can be loaded later.
        PrintWriter writer = new PrintWriter(new FileWriter(file));

        for (Workout workout : workouts) {
            writer.println(workout.toFileLine());
        }

        writer.close();
    }

    public static WorkoutManager loadWorkouts(String path) throws IOException {
        File file = new File(path);

        if (!file.exists()) {
            return new WorkoutManager(createStarterWorkouts());
        }

        ArrayList<Workout> workouts = new ArrayList<Workout>();
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line = reader.readLine();
        int lineNumber = 1;

        // Read every saved line and skip blank or comment lines.
        while (line != null) {
            if (!line.trim().isEmpty() && !line.startsWith("#")) {
                try {
                    workouts.add(Workout.fromFileLine(line));
                } catch (IllegalArgumentException exception) {
                    reader.close();
                    throw new IOException("Could not read workout data on line " + lineNumber + ": "
                            + exception.getMessage());
                }
            }

            line = reader.readLine();
            lineNumber++;
        }

        reader.close();
        return new WorkoutManager(workouts);
    }

    public static ArrayList<Workout> createStarterWorkouts() {
        ArrayList<Workout> workouts = new ArrayList<Workout>();

        workouts.add(new Workout("Running", 1, 1, 25, FitnessCalculator.estimateCaloriesBurned("Running", 25)));
        workouts.add(new Workout("Weightlifting", 4, 10, 35,
                FitnessCalculator.estimateCaloriesBurned("Weightlifting", 35)));
        workouts.add(new Workout("Walking", 1, 1, 20, FitnessCalculator.estimateCaloriesBurned("Walking", 20)));

        return workouts;
    }
}
