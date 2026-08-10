package com.ads.gateway.javasetupassignment;

import com.ads.gateway.javasetupassignment.Model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@SpringBootApplication
public class JavaSetupAssignmentApplication {



/**
 * CS425-SWE-202306 - Assignment 1.
 *
 * Command-line driver class for the Student Records Management application.
 */

    /** A student becomes a Platinum Alumni after this many years since admission. */
    private static final int PLATINUM_ALUMNI_YEARS = 30;

    public static void main(String[] args) {

        // ----- 3.2  Build the array of students from the sample data -----
        Student[] students = {
                new Student("110001", "Dave",   LocalDate.of(1951, 11, 18)),
                new Student("110002", "Anna",   LocalDate.of(1990, 12,  7)),
                new Student("110003", "Erica",  LocalDate.of(1974,  1, 31)),
                new Student("110004", "Carlos", LocalDate.of(2009,  8, 22)),
                new Student("110005", "Bob",    LocalDate.of(1990,  3,  5))
        };

        // ----- 3.3  Print all students, ascending by name -----
        printListOfStudents(students);

        // ----- 3.4  Platinum alumni, descending by date of admission -----
        List<Student> platinumAlumni = getListOfPlatinumAlumniStudents(students);
        printPlatinumAlumni(platinumAlumni);

        // ----- 3.5.1  printHelloWorld -----
        int[] numbers = { 3, 5, 7, 10, 14, 20, 21, 35, 70, 12 };
        printHelloWorld(numbers);

        // ----- 3.5.2  findSecondBiggest -----
        System.out.println("\n===== 3.5.2  findSecondBiggest =====");
        int[] sampleA = { 1, 2, 3, 4, 5 };
        int[] sampleB = { 19, 9, 11, 0, 12 };
        System.out.println(Arrays.toString(sampleA) + "  ->  " + findSecondBiggest(sampleA));
        System.out.println(Arrays.toString(sampleB) + "  ->  " + findSecondBiggest(sampleB));
    }

    // ===================================================================
    // 3.3  Print every student, in ascending order of student name
    // ===================================================================
    public static void printListOfStudents(Student[] students) {
        System.out.println("===== 3.3  All Students (ascending by Name) =====");
        printHeader();

        // Copy first so the caller's array keeps its original ordering.
        Student[] sorted = Arrays.copyOf(students, students.length);
        Arrays.sort(sorted, Comparator.comparing(Student::getName));

        for (Student student : sorted) {
            System.out.println(student);
        }
        System.out.println("Total: " + sorted.length + " student(s)");
    }

    // ===================================================================
    // 3.4  Return only the Platinum Alumni students
    //      (students admitted at least 30 years ago)
    // ===================================================================
    public static List<Student> getListOfPlatinumAlumniStudents(Student[] students) {
        List<Student> platinumAlumni = new ArrayList<>();
        LocalDate today = LocalDate.now();

        for (Student student : students) {
            LocalDate admitted = student.getDateOfAdmission();
            if (admitted == null) {
                continue;
            }
            int yearsSinceAdmission = Period.between(admitted, today).getYears();
            if (yearsSinceAdmission >= PLATINUM_ALUMNI_YEARS) {
                platinumAlumni.add(student);
            }
        }
        return platinumAlumni;
    }

    /** Prints the platinum alumni, descending by date of admission. */
    public static void printPlatinumAlumni(List<Student> platinumAlumni) {
        System.out.println("\n===== 3.4  Platinum Alumni (descending by Date of Admission) =====");
        printHeader();

        List<Student> sorted = new ArrayList<>(platinumAlumni);
        sorted.sort(Comparator.comparing(Student::getDateOfAdmission).reversed());

        for (Student student : sorted) {
            System.out.println(student);
        }
        System.out.println("Total: " + sorted.size() + " platinum alumni");
    }

    // ===================================================================
    // 3.5.1  printHelloWorld
    // ===================================================================
    public static void printHelloWorld(int[] numbers) {
        System.out.println("\n===== 3.5.1  printHelloWorld =====");
        for (int number : numbers) {
            if (number % 5 == 0 && number % 7 == 0) {
                System.out.println(number + " -> HelloWorld");
            } else if (number % 5 == 0) {
                System.out.println(number + " -> Hello");
            } else if (number % 7 == 0) {
                System.out.println(number + " -> World");
            }
        }
    }

    // ===================================================================
    // 3.5.2  findSecondBiggest  (single pass, no sorting)
    // ===================================================================
    public static int findSecondBiggest(int[] numbers) {
        if (numbers == null || numbers.length < 2) {
            throw new IllegalArgumentException(
                    "The array must contain at least 2 elements.");
        }

        int biggest = Integer.MIN_VALUE;
        int secondBiggest = Integer.MIN_VALUE;
        boolean secondFound = false;

        for (int number : numbers) {
            if (number > biggest) {
                secondBiggest = biggest;   // the old champion is demoted
                biggest = number;
                if (secondBiggest != Integer.MIN_VALUE) {
                    secondFound = true;
                }
            } else if (number < biggest && number > secondBiggest) {
                secondBiggest = number;
                secondFound = true;
            }
            // values equal to the current biggest are duplicates, so skipped
        }

        if (!secondFound) {
            throw new IllegalArgumentException(
                    "No second biggest value exists (all elements are equal).");
        }
        return secondBiggest;
    }

    // ===================================================================
    // Formatting helper
    // ===================================================================
    private static void printHeader() {
        System.out.printf("%-12s %-12s %-12s%n", "StudentId", "Name", "Admitted");
        System.out.println("------------------------------------");
    }
}
