package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

public class Student {
    @Getter
    @EqualsAndHashCode
    public class Student {

        private static int nextId = 1;

        @EqualsAndHashCode.Include
        private final String studentId;

        private String studentName;

        @Setter
        private Gender gender;

        @Setter
        private Address address;

        @Setter
        private Department department;

        private List<Course> registeredCourses;

        public enum Gender {
            MALE, FEMALE
        }
    }
}
