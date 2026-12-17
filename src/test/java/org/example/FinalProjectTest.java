
package org.example;

import org.example.Address;
import org.junit.jupiter.api.Test;
import util.Util;

import static org.junit.jupiter.api.Assertions.*;

public class FinalProjectTest {

    /**
     * Tests valid and invalid postal codes.
     */
    @Test
    public void testAddressValidation() {
        assertTrue(Address.isPostalCodeValid("A1B2C3"));
        assertTrue(Address.isPostalCodeValid("h2j3k4"));
        assertFalse(Address.isPostalCodeValid("123456"));
        assertFalse(Address.isPostalCodeValid("A1B2C"));
        assertFalse(Address.isPostalCodeValid(null));
    }

    /**
     * Tests the Address constructor and postal code setter.
     */
    @Test
    public void testAddressConstructorAndSetter() {
        Address address = new Address(
                123, "Main Street", "Montreal",
                Address.Province.QC, "h2j3k4"
        );

        assertEquals("H2J3K4", address.getPostalCode());

        address.setPostalCode("123456");
        assertEquals("H2J3K4", address.getPostalCode());

        address.setPostalCode("a1b2c3");
        assertEquals("A1B2C3", address.getPostalCode());
    }

    /**
     * Tests department name validation.
     */
    @Test
    public void testDepartmentValidation() {
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
        assertTrue(Department.isDepartmentNameValid("Mathematics"));
        assertFalse(Department.isDepartmentNameValid("Math123"));
        assertFalse(Department.isDepartmentNameValid("Science!"));
        assertFalse(Department.isDepartmentNameValid(null));
    }

    /**
     * Tests department construction and name formatting.
     */
    @Test
    public void testDepartmentConstructor() {
        Department department = new Department("computer SCIENCE");

        assertNotNull(department.getDepartmentId());
        assertEquals("Computer Science", department.getDepartmentName());

        department.setDepartmentName("math123");
        assertEquals("Computer Science", department.getDepartmentName());
    }

    /**
     * Tests assignment average calculation.
     */
    @Test
    public void testAssignmentAverage() {
        Assignment assignment = new Assignment("Quiz", 20);

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);

        assertEquals(90.0, assignment.calcAssignmentAvg(), 0.001);
    }

    /**
     * Tests that generated assignment scores are within range.
     */
    @Test
    public void testAssignmentRandomScores() {
        Assignment assignment = new Assignment("Exam", 50);

        assignment.getScores().add(null);
        assignment.getScores().add(null);
        assignment.getScores().add(null);

        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            assertNotNull(score);
            assertTrue(score >= 0 && score <= 100);
        }
    }

    /**
     * Tests course assignment weights.
     */
    @Test
    public void testCourseAssignmentWeights() {
        Department department = new Department("Mathematics");
        Course course = new Course("Calculus", 3.0, department);

        course.addAssignment("Quiz", 30);
        course.addAssignment("Exam", 70);

        assertTrue(course.isAssignmentWeightValid());

        course.addAssignment("Extra", 10);

        assertFalse(course.isAssignmentWeightValid());
    }

    /**
     * Tests registering and dropping a course.
     */
    @Test
    public void testStudentRegistrationAndDropping() {
        Department department = new Department("Mathematics");

        Address address = new Address(
                123, "Main Street", "Montreal",
                Address.Province.QC, "H2J3K4"
        );

        Student student = new Student(
                "Alex Smith", Student.Gender.MALE,
                address, department
        );

        Course course = new Course("Calculus", 3.0, department);
        course.addAssignment("Exam", 100);

        assertTrue(student.registerCourse(course));
        assertFalse(student.registerCourse(course));

        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(1, course.getAssignments().get(0).getScores().size());

        assertTrue(student.dropCourse(course));
        assertFalse(student.dropCourse(course));

        assertTrue(student.getRegisteredCourses().isEmpty());
        assertTrue(course.getRegisteredStudents().isEmpty());
    }

    /**
     * Tests weighted student grade calculations.
     */
    @Test
    public void testCourseWeightedAverage() {
        Department department = new Department("Mathematics");

        Address address = new Address(
                123, "Main Street", "Montreal",
                Address.Province.QC, "H2J3K4"
        );

        Student student = new Student(
                "Alex Smith", Student.Gender.MALE,
                address, department
        );

        Course course = new Course("Calculus", 3.0, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Exam", 60);

        student.registerCourse(course);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        int[] averages = course.calcStudentsAverage();

        assertEquals(86, averages[0]);
    }

    /**
     * Tests title-case formatting.
     */
    @Test
    public void testUtilTitleCase() {
        assertEquals("Computer Science",
                Util.toTitleCase("computer SCIENCE"));

        assertEquals("Alex Smith",
                Util.toTitleCase("aLEX sMITH"));
    }
}
