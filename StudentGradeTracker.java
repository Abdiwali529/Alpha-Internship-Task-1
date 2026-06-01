package studentgrade;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * CodeAlpha Java Internship - Task 1: Student Grade Tracker
 * Tracks student grades, calculates average, highest, and lowest scores.
 */
public class StudentGradeTracker {

    // ---- Inner class to hold one student's data ----
    static class Student {
        String name;
        ArrayList<Double> grades;

        Student(String name) {
            this.name = name;
            this.grades = new ArrayList<>();
        }

        void addGrade(double grade) {
            grades.add(grade);
        }

        double getAverage() {
            if (grades.isEmpty()) return 0;
            double sum = 0;
            for (double g : grades) sum += g;
            return sum / grades.size();
        }

        double getHighest() {
            if (grades.isEmpty()) return 0;
            double max = grades.get(0);
            for (double g : grades) if (g > max) max = g;
            return max;
        }

        double getLowest() {
            if (grades.isEmpty()) return 0;
            double min = grades.get(0);
            for (double g : grades) if (g < min) min = g;
            return min;
        }

        String getLetterGrade() {
            double avg = getAverage();
            if (avg >= 90) return "A";
            else if (avg >= 80) return "B";
            else if (avg >= 70) return "C";
            else if (avg >= 60) return "D";
            else return "F";
        }
    }

    // ---- Main program ----
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        boolean running = true;

        printBanner();

        while (running) {
            printMenu();
            System.out.print("  Enter your choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudent(sc, students);
                    break;
                case "2":
                    addGrades(sc, students);
                    break;
                case "3":
                    viewStudent(sc, students);
                    break;
                case "4":
                    printReport(students);
                    break;
                case "5":
                    running = false;
                    System.out.println("\n  Thank you! The program has been closed.\n");
                    break;
                default:
                    System.out.println("  ⚠  Please enter a valid choice (1-5).");
            }
        }
        sc.close();
    }

    static void printBanner() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║      STUDENT GRADE TRACKER — CodeAlpha       ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    static void printMenu() {
        System.out.println("\n┌─── MENU ───────────────────────────────┐");
        System.out.println("│  1. Add a new student                   │");
        System.out.println("│  2. Enter student grades                │");
        System.out.println("│  3. View a specific student's info      │");
        System.out.println("│  4. Summary Report                      │");
        System.out.println("│  5. Exit                                │");
        System.out.println("└─────────────────────────────────────────┘");
    }

    static void addStudent(Scanner sc, ArrayList<Student> students) {
        System.out.print("\n  Student name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("  ⚠  Cannot accept an empty name.");
            return;
        }
        // Check duplicate
        for (Student s : students) {
            if (s.name.equalsIgnoreCase(name)) {
                System.out.println("  ⚠  A student with this name already exists.");
                return;
            }
        }
        students.add(new Student(name));
        System.out.println("  ✓  Student '" + name + "' has been added successfully.");
    }

    static void addGrades(Scanner sc, ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("  ⚠  No students have been added yet. Please add a student first.");
            return;
        }
        System.out.print("\n  Student name: ");
        String name = sc.nextLine().trim();
        Student found = findStudent(name, students);
        if (found == null) {
            System.out.println("  ⚠  No student with this name was found.");
            return;
        }
        System.out.print("  How many subjects? ");
        int count;
        try {
            count = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  ⚠  Please enter a valid number.");
            return;
        }
        for (int i = 1; i <= count; i++) {
            System.out.print("  Subject " + i + " score (0-100): ");
            try {
                double grade = Double.parseDouble(sc.nextLine().trim());
                if (grade < 0 || grade > 100) {
                    System.out.println("  ⚠  Scores must be between 0 and 100.");
                    i--;
                    continue;
                }
                found.addGrade(grade);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Please enter a valid number.");
                i--;
            }
        }
        System.out.println("  ✓  Grades have been saved successfully.");
    }

    static void viewStudent(Scanner sc, ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("  ⚠  No students have been added yet.");
            return;
        }
        System.out.print("\n  Student name: ");
        String name = sc.nextLine().trim();
        Student found = findStudent(name, students);
        if (found == null) {
            System.out.println("  ⚠  No student with this name was found.");
            return;
        }
        System.out.println("\n  ┌── Student Information ─────────────────┐");
        System.out.printf("  │  Name    : %-30s│%n", found.name);
        System.out.printf("  │  Grades  : %-30s│%n", found.grades.toString());
        System.out.printf("  │  Average : %-4.2f                          │%n", found.getAverage());
        System.out.printf("  │  Highest : %-4.2f                          │%n", found.getHighest());
        System.out.printf("  │  Lowest  : %-4.2f                          │%n", found.getLowest());
        System.out.printf("  │  Grade   : %-30s│%n", found.getLetterGrade());
        System.out.println("  └────────────────────────────────────────┘");
    }

    static void printReport(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("  ⚠  No students have been added yet.");
            return;
        }
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                       SUMMARY REPORT                        ║");
        System.out.println("╠════════════════════╦═════════╦════════╦════════╦═════════════╣");
        System.out.println("║ Name               ║ Average ║Highest ║ Lowest ║ Grade       ║");
        System.out.println("╠════════════════════╬═════════╬════════╬════════╬═════════════╣");
        for (Student s : students) {
            System.out.printf("║ %-18s ║ %7.2f ║ %6.2f ║ %6.2f ║ %-11s ║%n",
                    s.name, s.getAverage(), s.getHighest(), s.getLowest(), s.getLetterGrade());
        }
        System.out.println("╚════════════════════╩═════════╩════════╩════════╩═════════════╝");

        // Class statistics
        double classTotal = 0;
        double classHigh = Double.MIN_VALUE;
        double classLow = Double.MAX_VALUE;
        int count = 0;
        for (Student s : students) {
            if (!s.grades.isEmpty()) {
                classTotal += s.getAverage();
                if (s.getHighest() > classHigh) classHigh = s.getHighest();
                if (s.getLowest() < classLow) classLow = s.getLowest();
                count++;
            }
        }
        if (count > 0) {
            System.out.printf("%n  Class Average  : %.2f%n", classTotal / count);
            System.out.printf("  Highest Score  : %.2f%n", classHigh);
            System.out.printf("  Lowest Score   : %.2f%n%n", classLow);
        }
    }

    static Student findStudent(String name, ArrayList<Student> students) {
        for (Student s : students) {
            if (s.name.equalsIgnoreCase(name)) return s;
        }
        return null;
    }
}