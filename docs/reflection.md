# Reflection

This project strengthened my understanding of how a complete Java program is built from smaller concepts. I practiced variables, conditionals, loops, methods, strings, ArrayLists, custom classes, encapsulation, exception handling, mathematical calculations, and text file input/output.

The concept I strengthened the most was object-oriented design. At first, it would have been easy to put every feature into `Main.java`, but separating the program into `Workout`, `WorkoutManager`, and `FitnessCalculator` made the code easier to understand. Each class has a clear responsibility: one workout record, the workout collection, and fitness-related calculations.

One challenge was saving and loading workouts from a text file. The program needed to turn a workout object into a line of text, then turn that line back into an object later. I solved this by using a consistent separator format and adding exception handling for invalid file lines.

Another challenge was keeping console input safe. Users can type letters when the program expects numbers, so the input methods use `try/catch` and loops to keep asking until the user enters valid data. This made the program more reliable and easier to use.

This project connects to future programming courses because it models real data with objects and organizes behavior into separate classes. If I had more time, I would add workout dates, editing and deleting workouts, more detailed exercise categories, and maybe charts or weekly summaries.
