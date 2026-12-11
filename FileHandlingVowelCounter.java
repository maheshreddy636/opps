import java.io.*;
import java.util.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileHandlingVowelCounter {

    private static final String VOWELS = "aeiou";

    private static void count(int value, int[] counts) {
        if (value >= 'A' && value <= 'Z') value += 'a' - 'A';
        int index = VOWELS.indexOf(value);
        if (index >= 0) counts[index]++;
    }

    public static void countVowelsCharacterStream(String filename) {
        int[] counts = new int[VOWELS.length()];
        try (Reader input = Files.newBufferedReader(Path.of(filename), StandardCharsets.UTF_8)) {
            int value;
            while ((value = input.read()) != -1) count(value, counts);
            displayVowelResult(counts, Arrays.stream(counts).sum(), "Character Stream");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void countVowelsByteStream(String filename) {
        int[] counts = new int[VOWELS.length()];
        try (InputStream input = new BufferedInputStream(Files.newInputStream(Path.of(filename)))) {
            int value;
            while ((value = input.read()) != -1) count(value, counts);
            displayVowelResult(counts, Arrays.stream(counts).sum(), "Byte Stream");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void displayVowelResult(int[] counts, int total, String method) {
        System.out.println("\n--- Vowel Count (" + method + ") ---");
        System.out.println("Total vowels: " + total);
        int maximum = Arrays.stream(counts).max().orElse(0);
        StringJoiner mostFrequent = new StringJoiner(", ");
        for (int i = 0; i < counts.length; i++) {
            char vowel = VOWELS.charAt(i);
            System.out.println(vowel + ": " + counts[i]);
            if (maximum > 0 && counts[i] == maximum) mostFrequent.add(String.valueOf(vowel));
        }
        System.out.println("Most frequent vowel: " + (total == 0 ? "none" : mostFrequent));
    }

    // File Operations
    public static void createFile(String name) {
        try {
            File f = new File(name);
            if (f.createNewFile())
                System.out.println("File created: " + f.getName());
            else
                System.out.println("File already exists.");
        } catch (IOException e) {
            System.out.println("Error creating file.");
        }
    }

    public static void renameFile(String oldName, String newName) {
        File oldFile = new File(oldName);
        File newFile = new File(newName);
        if (oldFile.renameTo(newFile))
            System.out.println("File renamed successfully.");
        else
            System.out.println("Rename failed.");
    }

    public static void deleteFile(String name) {
        File f = new File(name);
        if (f.delete())
            System.out.println("File deleted successfully.");
        else
            System.out.println("File not found or cannot be deleted.");
    }

    public static void createDirectory(String dirName) {
        File dir = new File(dirName);
        if (dir.mkdir())
            System.out.println("Directory created successfully.");
        else
            System.out.println("Directory already exists or failed.");
    }

    public static void findAbsolutePath(String name) {
        File f = new File(name);
        System.out.println("Absolute Path: " + f.getAbsolutePath());
    }

    public static void listFilesInDirectory(String dirName) {
        File dir = new File(dirName);
        if (dir.exists() && dir.isDirectory()) {
            String[] files = dir.list();
            if (files == null) {
                System.out.println("Unable to list directory.");
                return;
            }
            Arrays.sort(files);
            System.out.println("\nFiles in " + dirName + ":");
            for (String file : files)
                System.out.println(file);
        } else {
            System.out.println("Invalid directory.");
        }
    }

    // Main Method - Menu-driven program
    public static void main(String[] args) {
        if (args.length > 1) {
            System.err.println("Usage: java FileHandlingVowelCounter [file]");
            return;
        }
        if (args.length == 1) {
            countVowelsCharacterStream(args[0]);
            countVowelsByteStream(args[0]);
            return;
        }
        try (Scanner sc = new Scanner(System.in)) {
            runMenu(sc);
        } catch (NoSuchElementException endOfInput) {
            System.out.println("Input ended. Closing file menu.");
        }
    }

    private static void runMenu(Scanner sc) {
        int choice = 0;

        do {
            System.out.println("\n FILE HANDLING MENU ");
            System.out.println("1. Create a new file");
            System.out.println("2. Rename a file");
            System.out.println("3. Delete a file");
            System.out.println("4. Create a directory");
            System.out.println("5. Find absolute path of a file");
            System.out.println("6. Display all file names in a directory");
            System.out.println("7. Count vowels (Character Stream)");
            System.out.println("8. Count vowels (Byte Stream)");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            if (!sc.hasNextLine()) return;
            try {
                choice = Integer.parseInt(sc.nextLine().strip());
            } catch (NumberFormatException error) {
                System.out.println("Enter a menu number from 1 to 9.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter file name: ");
                    createFile(sc.nextLine());
                    break;
                case 2:
                    System.out.print("Enter old file name: ");
                    String oldName = sc.nextLine();
                    System.out.print("Enter new file name: ");
                    renameFile(oldName, sc.nextLine());
                    break;
                case 3:
                    System.out.print("Enter file name to delete: ");
                    deleteFile(sc.nextLine());
                    break;
                case 4:
                    System.out.print("Enter directory name: ");
                    createDirectory(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Enter file name: ");
                    findAbsolutePath(sc.nextLine());
                    break;
                case 6:
                    System.out.print("Enter directory name: ");
                    listFilesInDirectory(sc.nextLine());
                    break;
                case 7:
                    countVowelsCharacterStream("notes.txt");
                    break;
                case 8:
                    countVowelsByteStream("notes.txt");
                    break;
                case 9:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again!");
            }

        } while (choice != 9);
    }
}
