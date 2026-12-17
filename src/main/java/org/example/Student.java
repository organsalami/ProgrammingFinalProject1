
package org.example;

import lombok.*;
import java.util.ArrayList;
import java.util.List;
import util.Util;

@Getter
@Setter
@EqualsAndHashCode
public class Student {

    private static int nextId = 1;

    @EqualsAndHashCode.Include
    @Setter
    private final String studentId;

    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;

    @Setter
    private List<Course> registeredCourses;

    public enum Gender {
        MALE, FEMALE
    }

    /**
     * Creates a student with an automatic ID.
     *
     * @param studentName the student name
     * @param gender the student's gender
     * @param address the student's address
     * @param department the student's department
     */
    public Student(String studentName, Gender gender,
                   Address address, Department department) {

        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;

        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Updates the student's name in title case.
     *
     * @param studentName the new student name
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Returns simplified student information.
     *
     * @return student ID, name, and department name
     */
    public String toSimplifiedString() {

        String departmentName = department == null
                ? "null"
                : department.getDepartmentName();

        return studentId + " - " + studentName
                + " - " + departmentName;
    }

    /**
     * Returns detailed student information.
     *
     * @return the student details and registered courses
     */
    @Override
    public String toString() {

        String result = "Student ID: " + studentId
                + "\nName: " + studentName
                + "\nGender: " + gender
                + "\nAddress: " + address
                + "\nDepartment: " + department
                + "\nRegistered Courses:\n";

        for (Course course : registeredCourses) {
            result += course.toSimplifiedString() + "\n";
        }

        return result;
    }

    /**
     * Registers this student in a course.
     *
     * @param course the course to register
     * @return true if registered, otherwise false
     */
    public boolean registerCourse(Course course) {

        if (course == null) {
            return false;
        }

        return course.registerStudent(this);
    }

    /**
     * Drops a course and removes the student's scores.
     *
     * @param course the course to drop
     * @return true if removed, otherwise false
     */
    public boolean dropCourse(Course course) {

        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        int index = course.getRegisteredStudents().indexOf(this);

        if (index < 0) {
            return false;
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(index);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(index);
        }

        course.getFinalScores().remove(index);

        return true;
    }
}
