package vn.edu.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatementCoverageTest {

    NumberAnalyzer analyzer = new NumberAnalyzer();

    @Test
    void positiveAndNegative() {
        assertEquals(1,
            analyzer.countPositive(new int[]{4, -2}));
    }

    @Test
    void allNonPositive() {
        assertEquals(0,
            analyzer.countPositive(new int[]{-1, 0}));
    }
}