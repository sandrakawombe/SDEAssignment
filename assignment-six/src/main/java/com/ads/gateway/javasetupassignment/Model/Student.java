package com.ads.gateway.javasetupassignment.Model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single University student record.
 *
 * CS425-SWE-202306 - Assignment 1, task 3.1.
 */
public class Student {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("MM/dd/yyyy");

    // ------------------------------------------------------------------
    // Data fields (instance variables)
    // ------------------------------------------------------------------
    private String studentId;
    private String name;
    private LocalDate dateOfAdmission;

    // ------------------------------------------------------------------
    // Constructors (3, including the default no-argument constructor)
    // ------------------------------------------------------------------

    /** 1. Default (no-argument) constructor. */
    public Student() {
        this("", "", LocalDate.now());
    }

    /** 2. Partial constructor - studentId and name only. */
    public Student(String studentId, String name) {
        this(studentId, name, LocalDate.now());
    }

    /** 3. Full constructor - all three data fields. */
    public Student(String studentId, String name, LocalDate dateOfAdmission) {
        this.studentId = studentId;
        this.name = name;
        this.dateOfAdmission = dateOfAdmission;
    }

    // ------------------------------------------------------------------
    // Getters (accessors) and Setters (mutators)
    // ------------------------------------------------------------------

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfAdmission() {
        return dateOfAdmission;
    }

    public void setDateOfAdmission(LocalDate dateOfAdmission) {
        this.dateOfAdmission = dateOfAdmission;
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    /** Formats the admission date as MM/dd/yyyy for console display. */
    public String getFormattedDateOfAdmission() {
        return dateOfAdmission == null ? "" : dateOfAdmission.format(DATE_FORMAT);
    }

    @Override
    public String toString() {
        return String.format("%-12s %-12s %-12s",
                studentId, name, getFormattedDateOfAdmission());
    }
}