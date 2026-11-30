
package vn.edu.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PathCoverageTest {

    NumberAnalyzer analyzer = new NumberAnalyzer();

    @Test
    void pathTT() {
        assertEquals(2, analyzer.countPositive(new int[]{1, 2}));
    }

    @Test
    void pathTF() {
        assertEquals(1, analyzer.countPositive(new int[]{1, 0}));
    }

    @Test
    void pathFT() {
        assertEquals(1, analyzer.countPositive(new int[]{-1, 2}));
    }

    @Test
    void pathFF() {
        assertEquals(0, analyzer.countPositive(new int[]{0, -2}));
    }
}

