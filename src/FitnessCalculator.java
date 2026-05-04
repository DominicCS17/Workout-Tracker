public class FitnessCalculator {
    public static double estimateCaloriesBurned(String exerciseName, int minutes) {
        return minutes * getCaloriesPerMinute(exerciseName);
    }

    public static double calculateBmr(String sex, double weightKg, double heightCm, int age) {
        // Mifflin-St Jeor BMR formula before the sex-specific adjustment.
        double baseBmr = 10 * weightKg + 6.25 * heightCm - 5 * age;

        if (sex.equalsIgnoreCase("male") || sex.equalsIgnoreCase("m")) {
            return baseBmr + 5;
        }

        if (sex.equalsIgnoreCase("female") || sex.equalsIgnoreCase("f")) {
            return baseBmr - 161;
        }

        throw new IllegalArgumentException("Sex must be male or female.");
    }

    public static double getCaloriesPerMinute(String exerciseName) {
        String exercise = exerciseName.toLowerCase();

        if (exercise.contains("running") || exercise.contains("run")) {
            return 10.0;
        } else if (exercise.contains("cycling") || exercise.contains("bike")) {
            return 8.0;
        } else if (exercise.contains("weightlifting") || exercise.contains("weights")
                || exercise.contains("lifting")) {
            return 6.0;
        } else if (exercise.contains("walking") || exercise.contains("walk")) {
            return 4.0;
        }

        return 5.0;
    }
}
