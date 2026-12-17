package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

    @Getter
    @Setter
    @EqualsAndHashCode
    public class Assignment {
        private static int nextId = 1;

        @Setter
        private final String assignmentId;
        private String assignmentName;
        private double weight;
        private List<Integer> scores;


    }
