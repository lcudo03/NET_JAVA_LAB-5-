package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProblemTest {

    @Test
    public void shouldReturnAtLeastOneItemWhenAnyItemFits() {
        Problem problem = new Problem(10, 1, 1, 10);

        Result result = problem.solve(15);

        assertFalse(result.isEmpty());
    }

    @Test
    public void shouldReturnEmptyResultWhenNoItemFits() {
        Problem problem = new Problem(10, 1, 5, 10);

        Result result = problem.solve(4);

        assertTrue(result.isEmpty());
        assertEquals(0, result.getTotalWeight());
        assertEquals(0, result.getTotalValue());
    }

    @Test
    public void generatedItemsShouldBeWithinGivenBounds() {
        int lowerBound = 1;
        int upperBound = 10;

        Problem problem = new Problem(20, 5, lowerBound, upperBound);

        for (Item item : problem.getItems()) {
            assertTrue(item.getValue() >= lowerBound && item.getValue() <= upperBound);
            assertTrue(item.getWeight() >= lowerBound && item.getWeight() <= upperBound);
        }
    }

    @Test
    public void shouldCalculateCorrectWeightAndValueForKnownInstance() {
        Problem problem = new Problem(3, 1, 1, 10);

        Result result = problem.solve(10);

        assertTrue(result.getTotalWeight() <= 10);
        assertEquals(calculateWeight(result), result.getTotalWeight());
        assertEquals(calculateValue(result), result.getTotalValue());
    }

    private int calculateWeight(Result result) {
        int sum = 0;

        for (var entry : result.getSelectedItems().entrySet()) {
            Item item = entry.getKey();
            int count = entry.getValue();

            sum += item.getWeight() * count;
        }

        return sum;
    }

    private int calculateValue(Result result) {
        int sum = 0;

        for (var entry : result.getSelectedItems().entrySet()) {
            Item item = entry.getKey();
            int count = entry.getValue();

            sum += item.getValue() * count;
        }

        return sum;
    }
}