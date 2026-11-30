package vn.edu.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StatementCoverageTest {
    private final NumberAnalyzer analyzer = new NumberAnalyzer();

    @Test
    void coversPositiveAndNonPositiveStatements() {
        assertEquals(1, analyzer.countPositive(new int[]{4, -2}));
    }
}
