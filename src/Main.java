import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final String DATA_FILE = "data/workouts.txt";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        WorkoutManager manager = loadWorkoutManager();
        boolean running = true;

        System.out.println("Workout Tracker");
        System.out.println("Track workouts, reps, calories, and BMR in one console program.\n");

        while (running) {
            printMenu();
            int choice = readInt(input, "Choose an option: ", 1, 8);
            System.out.println();

            // The menu uses conditionals to choose which project feature to run.
            if (choice == 1) {
                addWorkout(input, manager);
            } else if (choice == 2) {
                printWorkoutHistory(manager.getWorkouts());
            } else if (choice == 3) {
                searchWorkouts(input, manager);
            } else if (choice == 4) {
                System.out.println("Total reps: " + manager.calculateTotalReps());
            } else if (choice == 5) {
                System.out.printf("Estimated calories burned: %.1f%n", manager.calculateTotalCalories());
            } else if (choice == 6) {
                calculateBmr(input);
            } else if (choice == 7) {
                showWorkoutStatistics(manager);
            } else {
                saveWorkoutManager(manager);
                running = false;
            }

            System.out.println();
        }

        System.out.println("Workout data saved. Keep moving!");
        input.close();
    }

    private static WorkoutManager loadWorkoutManager() {
        try {
            return WorkoutManager.loadWorkouts(DATA_FILE);
        } catch (IOException exception) {
            System.out.println("Workout data could not be loaded: " + exception.getMessage());
            System.out.println("Starter workouts will be used instead.\n");
            return new WorkoutManager(WorkoutManager.createStarterWorkouts());
        }
    }

    private static void saveWorkoutManager(WorkoutManager manager) {
        try {
            manager.saveWorkouts(DATA_FILE);
            System.out.println("Saved workout data to " + DATA_FILE + ".");
        } catch (IOException exception) {
            System.out.println("The workout data could not be saved: " + exception.getMessage());
        }
    }

    private static void printMenu() {
        System.out.println("1. Add a workout");
        System.out.println("2. View workout history");
        System.out.println("3. Search workouts by exercise name");
        System.out.println("4. Calculate total reps");
        System.out.println("5. Estimate calories burned");
        System.out.println("6. Calculate Basal Metabolic Rate, BMR");
        System.out.println("7. Show workout statistics");
        System.out.println("8. Save and quit");
    }

    private static void addWorkout(Scanner input, WorkoutManager manager) {
        System.out.print("Exercise name: ");
        String exerciseName = readRequiredLine(input);

        int sets = readInt(input, "Sets: ", 1, 100);
        int reps = readInt(input, "Reps per set: ", 1, 1000);
        int minutes = readInt(input, "Minutes: ", 1, 10000);

        manager.addWorkout(exerciseName, sets, reps, minutes);
        double calories = FitnessCalculator.estimateCaloriesBurned(exerciseName, minutes);
        System.out.printf("Added %s. Estimated calories burned: %.1f%n", exerciseName, calories);
    }

    private static void searchWorkouts(Scanner input, WorkoutManager manager) {
        System.out.print("Exercise name to search for: ");
        String exerciseName = readRequiredLine(input);
        ArrayList<Workout> matches = manager.searchByExerciseName(exerciseName);
        printWorkoutHistory(matches);
    }

    private static void calculateBmr(Scanner input) {
        System.out.print("Sex (male/female): ");
        String sex = readRequiredLine(input);
        double weightKg = readDouble(input, "Weight in kg: ", 1.0, 1000.0);
        double heightCm = readDouble(input, "Height in cm: ", 1.0, 300.0);
        int age = readInt(input, "Age: ", 1, 130);

        try {
            double bmr = FitnessCalculator.calculateBmr(sex, weightKg, heightCm, age);
            System.out.printf("Estimated BMR: %.1f calories per day%n", bmr);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static void showWorkoutStatistics(WorkoutManager manager) {
        Workout highest = manager.findHighestCalorieWorkout();

        System.out.println("Workout Statistics");
        System.out.println("------------------");
        System.out.println("Workout count: " + manager.getWorkouts().size());
        System.out.println("Total reps: " + manager.calculateTotalReps());
        System.out.println("Total minutes: " + manager.calculateTotalMinutes());
        System.out.printf("Total calories: %.1f%n", manager.calculateTotalCalories());
        System.out.printf("Average calories per workout: %.1f%n", manager.calculateAverageCalories());

        if (highest == null) {
            System.out.println("Highest calorie workout: None");
        } else {
            System.out.printf("Highest calorie workout: %s (%.1f calories)%n", highest.getExerciseName(),
                    highest.getCaloriesBurned());
        }
    }

    private static void printWorkoutHistory(ArrayList<Workout> workouts) {
        if (workouts.size() == 0) {
            System.out.println("No workouts found.");
            return;
        }

        System.out.printf("%-18s %-6s %-8s %-8s %-10s %-10s%n", "Exercise", "Sets", "Reps", "Minutes",
                "TotalReps", "Calories");

        for (Workout workout : workouts) {
            System.out.printf("%-18s %-6d %-8d %-8d %-10d %-10.1f%n",
                    trimTo(workout.getExerciseName(), 18), workout.getSets(), workout.getReps(),
                    workout.getMinutes(), workout.getTotalReps(), workout.getCaloriesBurned());
        }
    }

    private static int readInt(Scanner input, String prompt, int min, int max) {
        int number = min - 1;
        boolean valid = false;

        // This loop and try/catch keep the program running after invalid input.
        while (!valid) {
            System.out.print(prompt);
            String text = input.nextLine();

            try {
                number = Integer.parseInt(text);

                if (number >= min && number <= max) {
                    valid = true;
                } else {
                    System.out.println("Please enter a number from " + min + " to " + max + ".");
                }
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }

        return number;
    }

    private static double readDouble(Scanner input, String prompt, double min, double max) {
        double number = min - 1;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            String text = input.nextLine();

            try {
                number = Double.parseDouble(text);

                if (number >= min && number <= max) {
                    valid = true;
                } else {
                    System.out.println("Please enter a number from " + min + " to " + max + ".");
                }
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }

        return number;
    }

    private static String readRequiredLine(Scanner input) {
        String text = input.nextLine().trim();

        while (text.isEmpty()) {
            System.out.print("Please enter a value: ");
            text = input.nextLine().trim();
        }

        return text;
    }

    private static String trimTo(String text, int maxLength) {
        if (text.length() <= maxLength) {
            return text;
        }

        return text.substring(0, maxLength - 3) + "...";
    }
}
