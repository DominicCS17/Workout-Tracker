# Workout Tracker

Workout Tracker is a Java console program that helps users organize workouts and understand basic fitness data. The program stores workout history, searches by exercise name, calculates total reps, estimates calories burned, calculates Basal Metabolic Rate (BMR), shows workout statistics, and saves workout data to a text file.

## Project Goal

The goal of this project is to demonstrate core Programming Principles I skills in one complete program. It uses variables, conditionals, loops, methods, strings, arrays, ArrayLists, custom classes, encapsulation, exception handling, mathematical calculations, and text file input/output.

## Features

- Add a workout with exercise name, sets, reps, and minutes
- View workout history in a formatted table
- Search workouts by exercise name
- Calculate total reps across all workouts
- Estimate calories burned using calories-per-minute rules
- Calculate Basal Metabolic Rate (BMR) with the Mifflin-St Jeor formula
- Show workout statistics, including totals and highest calorie workout
- Save and load workout data from `data/workouts.txt`
- Recover from invalid number input using `try/catch`

## How to Run

Compile the project from this folder:

```bash
javac -d out src/*.java
```

Run the program:

```bash
java -cp out Main
```

Workout records are saved in:

```text
data/workouts.txt
```

## Folder Structure

```text
Workout-Tracker
|-- README.md
|-- data
|   `-- workouts.txt
|-- docs
|   |-- project-checklist.md
|   |-- proposal.md
|   `-- reflection.md
`-- src
    |-- FitnessCalculator.java
    |-- Main.java
    |-- Workout.java
    `-- WorkoutManager.java
```

## Classes

### `Workout`

Stores one workout:

- Exercise name
- Sets
- Reps per set
- Minutes
- Calories burned

### `WorkoutManager`

Manages all workouts:

- Adds workouts
- Views workouts
- Searches workouts
- Calculates total reps
- Calculates total calories
- Saves and loads workouts

### `FitnessCalculator`

Handles math calculations:

- Estimates calories burned
- Calculates BMR

## Programming Concepts Used

### Java Fundamentals

- Variables and data types store exercise names, sets, reps, minutes, calories, weight, height, and age.
- Conditional statements appear in menu choices, exercise calorie rules, BMR sex selection, and input validation.
- Loops keep the menu running, validate input, print workouts, search workouts, and calculate totals.
- Methods with parameters and return values organize the program into smaller readable pieces.

### Strings, Characters, and Math

- String input is collected with `Scanner`.
- Workout records are parsed from text file lines using `split`.
- String comparison and `contains` are used for exercise searching.
- Character cleanup is used when saving workout names by replacing the file separator character.
- Math is used to calculate total reps, calories burned, averages, and BMR.

### Arrays and Data Organization

- An `ArrayList<Workout>` stores the workout history.
- A `String[]` is used when saved workout lines are split into fields.
- The project demonstrates structured data organization through objects stored in a collection.

### Objects and Classes

The program includes three custom classes in addition to `Main`:

- `Workout` models one workout.
- `WorkoutManager` manages the workout list, searching, totals, and file input/output.
- `FitnessCalculator` handles calorie estimates and BMR calculations.

### Exception Handling and Text I/O

- The program uses `try/catch` to handle invalid number input.
- The program uses `try/catch` to handle file loading, file saving, and malformed data.
- Workout data is read from and written to `data/workouts.txt`.

## Reflection

This project helped me strengthen my understanding of how small programming concepts work together in a complete application. The most important part was learning how to separate responsibilities between classes. Instead of putting every line of code in `Main`, I used `Workout` to represent one workout, `WorkoutManager` to manage the list and saved data, and `FitnessCalculator` to handle fitness math.

The biggest challenge was balancing simple console input with meaningful calculations. Saving and loading workouts required string parsing, exception handling, and careful formatting. BMR and calorie estimates also required formulas, conditionals, and decimal values. If I had more time, I would add workout dates, edit/delete options, and more detailed exercise categories.

## Course Alignment

This project aligns with Programming Principles I chapters 1-9 and 12 because it uses program structure, variables, expressions, selection statements, loops, strings, methods, arrays, objects, classes, encapsulation, exception handling, mathematical calculations, and text I/O.
