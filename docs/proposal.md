# Workout Tracker Proposal

My project will be a Workout and Fitness Tracker. The program will allow users to add workouts, view workout history, search workouts by exercise name, calculate total reps, estimate calories burned, and calculate basal metabolic rate. This project solves the problem of helping users organize workouts and understand basic fitness data in one console program.

This project will use Java concepts from Programming Principles I, including variables, conditionals, loops, methods, strings, ArrayLists, custom classes, encapsulation, exception handling, mathematical calculations, and text file input/output.

## Planned Features

- Add a workout
- View workout history
- Search workouts by exercise name
- Calculate total reps
- Estimate calories burned
- Calculate Basal Metabolic Rate, BMR
- Show workout statistics
- Save and quit

## Planned Classes

- `Main.java`: Runs the menu and handles user input.
- `Workout.java`: Stores one workout.
- `WorkoutManager.java`: Manages all workouts and file storage.
- `FitnessCalculator.java`: Handles calorie and BMR calculations.

## Calorie Estimate

The program estimates calories burned with:

```text
calories = minutes * calories burned per minute
```

Exercise rules:

- Running: 10 calories per minute
- Cycling: 8 calories per minute
- Weightlifting: 6 calories per minute
- Walking: 4 calories per minute
- Other: 5 calories per minute

## BMR Formula

The program uses the Mifflin-St Jeor formula.

For males:

```text
BMR = 10 * weightKg + 6.25 * heightCm - 5 * age + 5
```

For females:

```text
BMR = 10 * weightKg + 6.25 * heightCm - 5 * age - 161
```
