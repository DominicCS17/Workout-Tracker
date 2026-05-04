public class Workout {
    private String exerciseName;
    private int sets;
    private int reps;
    private int minutes;
    private double caloriesBurned;

    public Workout(String exerciseName, int sets, int reps, int minutes, double caloriesBurned) {
        this.exerciseName = exerciseName;
        this.sets = sets;
        this.reps = reps;
        this.minutes = minutes;
        this.caloriesBurned = caloriesBurned;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public int getSets() {
        return sets;
    }

    public int getReps() {
        return reps;
    }

    public int getMinutes() {
        return minutes;
    }

    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    public int getTotalReps() {
        return sets * reps;
    }

    public String toFileLine() {
        return clean(exerciseName) + "|" + sets + "|" + reps + "|" + minutes + "|" + caloriesBurned;
    }

    // Converts one saved text-file line back into a Workout object.
    public static Workout fromFileLine(String line) {
        String[] parts = line.split("\\|");

        if (parts.length != 5) {
            throw new IllegalArgumentException("Each workout line must have 5 fields.");
        }

        String exerciseName = parts[0].trim();
        int sets = Integer.parseInt(parts[1]);
        int reps = Integer.parseInt(parts[2]);
        int minutes = Integer.parseInt(parts[3]);
        double caloriesBurned = Double.parseDouble(parts[4]);

        return new Workout(exerciseName, sets, reps, minutes, caloriesBurned);
    }

    private String clean(String value) {
        return value.replace("|", "-").trim();
    }
}
