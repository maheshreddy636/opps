# Object-oriented Java laboratory

Eight standalone exercises cover abstraction, exceptions, threads, file handling, and desktop interfaces. Compile them with `javac *.java` from the repository root, then run the class you want to explore.

| Command | Exercise |
| --- | --- |
| `java Exp6_1` | An abstract device class and a discount interface |
| `java EmployeeValidation` | Employee validation with custom exceptions |
| `java Q1_MultiThreadRunnable` | Word and vowel tasks using `Runnable` |
| `java Q2_MultiThreadExtend` | Even and odd number threads |
| `java Q3_MultiThread` | Multiplication tables and divisors |
| `java FileHandlingVowelCounter` | File operations and vowel counts |
| `java StudentRegistration` | A Swing registration form and display window |
| `java CalculatorGUI` | A desktop calculator with Swing event handling |

The Swing examples require a graphical desktop. Thread output can interleave across runs.

## Compare two ways to read a file

With JDK 11 or newer, compile the exercises and pass a UTF-8 text file to the vowel counter.

```sh
javac *.java
java FileHandlingVowelCounter README.md
```

It reads the same file twice, once as characters and once as bytes. Both runs count A, E, I, O, and U in either case. Ties list every winning vowel. A file containing `rhythms` reports zero vowels. With no argument the original file-operations menu opens.

Run the console regression checks after compiling. They cover employee validation boundaries, incomplete input, and agreement between the two stream implementations.

```sh
python -m unittest discover -s tests -v
```
