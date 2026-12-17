package org.example;

import lombok.*;
import java.util.ArrayList;
import java.util.List;
import util.Util;

@Getter
@Setter
@EqualsAndHashCode
public class Course {

    private static int nextId = 1;

    @EqualsAndHashCode.Include
    @Setter
    private final String courseId;

    private String courseName;
    private double credits;
    private Department department;

    @Setter
    private List<Assignment> assignments;

    @Setter
    private List<Student> registeredStudents;

    @Setter
    private List<Integer> finalScores;

    /**
     * Creates a course with an automatic ID.
     *
     * @param courseName the course name
     * @param credits the number of credits
     * @param department the course department
     */
    public Course(String courseName, double credits,
                  Department department) {

        this.courseId = "C-" + department.getDepartmentId()
                + "-" + String.format("%02d", nextId++);

        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;

        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * Updates the course name in title case.
     *
     * @param courseName the new course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Adds an assignment and creates score positions
     * for students already registered.
     *
     * @param assignmentName the assignment name
     * @param weight the assignment weight
     * @return true after adding the assignment
     */
    public boolean addAssignment(String assignmentName, double weight) {

        Assignment assignment = new Assignment(assignmentName, weight);

        for (Student student : registeredStudents) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * Checks whether assignment weights total 100%.
     *
     * @return true if the total is 100
     */
    public boolean isAssignmentWeightValid() {

        double total = 0;

        for (Assignment assignment : assignments) {
            total += assignment.getWeight();
        }

        return Math.abs(total - 100.0) < 0.000001;
    }

    /**
     * Returns basic course information.
     *
     * @return the simplified course description
     */
    public String toSimplifiedString() {

        return courseId + " - " + courseName
                + " - " + credits + " credits - "
                + department.getDepartmentName();
    }

    /**
     * Registers a student and adds score placeholders.
     *
     * @param student the student to register
     * @return true if registered, false if already registered
     */
    public boolean registerStudent(Student student) {

        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);

        return true;
    }

    /**
     * Calculates every student's weighted final grade.
     *
     * @return an array of final grades
     */
    public int[] calcStudentsAverage() {

        int[] results = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {

            double total = 0;

            for (Assignment assignment : assignments) {

                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    total += score * assignment.getWeight() / 100.0;
                }
            }

            results[i] = (int) Math.round(total);
        }

        return results;
    }

    /**
     * Generates assignment scores and updates final grades.
     */
    public void generateScores() {

        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        finalScores.clear();

        for (int average : averages) {
            finalScores.add(average);
        }
    }

    /**
     * Displays student grades and assignment averages.
     */
    public void displayScores() {

        System.out.println("Course: " + courseName
                + " (" + courseId + ")");

        System.out.printf("%-20s", "Student");

        for (Assignment assignment : assignments) {
            System.out.printf("%-16s", assignment.getAssignmentName());
        }

        System.out.printf("%-16s%n", "Final Score");

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < registeredStudents.size(); i++) {

            System.out.printf("%-20s",
                    registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {

                Integer score = assignment.getScores().get(i);

                System.out.printf("%-16s",
                        score == null ? "-" : score.toString());
            }

            System.out.printf("%-16d%n", averages[i]);
        }

        System.out.printf("%-20s", "Average");

        for (Assignment assignment : assignments) {
            System.out.printf("%-16.1f",
                    assignment.calcAssignmentAvg());
        }

        System.out.println();
    }

    /**
     * Returns detailed course information.
     *
     * @return the course description and student information
     */
    @Override
    public String toString() {

        String result = toSimplifiedString() + "\nAssignments:\n";

        for (Assignment assignment : assignments) {
            result += assignment + "\n";
        }

        result += "Registered Students:\n";

        for (Student student : registeredStudents) {
            result += student.toSimplifiedString() + "\n";
        }

        result += "Assignment weights valid: "
                + isAssignmentWeightValid();

        return result;
    }
}