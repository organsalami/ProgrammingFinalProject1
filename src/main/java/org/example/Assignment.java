package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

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


    /**
     * Creates an assignment with an automatic ID.
     *
     * @param assignmentName the assignment name
     * @param weight the assignment weight
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average of the available scores.
     *
     * @return the average score, or 0 if none exist
     */
    public double calcAssignmentAvg() {

        int sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return (double) sum / count;
    }

    /**
     * Generates random grades for all score positions.
     */
    public void generateRandomScore() {

        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {

            int number = random.nextInt(11);
            int score;

            if (number == 0) {
                score = random.nextInt(60);

            } else if (number <= 2) {
                score = 60 + random.nextInt(10);

            } else if (number <= 4) {
                score = 70 + random.nextInt(10);

            } else if (number <= 8) {
                score = 80 + random.nextInt(10);

            } else {
                score = 90 + random.nextInt(11);
            }

            scores.set(i, score);
        }
    }

    /**
     * Returns basic assignment information.
     *
     * @return assignment ID, name, and weight
     */
    @Override
    public String toString() {
        return assignmentId + " - " + assignmentName
                + " - " + weight + "%";
    }
}
