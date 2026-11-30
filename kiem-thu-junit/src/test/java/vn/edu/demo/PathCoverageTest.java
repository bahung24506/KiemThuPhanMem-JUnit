package vn.edu.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PathCoverageTest {
    private final NumberAnalyzer analyzer = new NumberAnalyzer();

    // Với 2 lần lặp, mỗi phần tử có 2 nhánh: dương (T) hoặc không dương (F).
    // Bốn đường đi: TT, TF, FT, FF.
    @Test void pathTT() { assertEquals(2, analyzer.countPositive(new int[]{1, 2})); }
    @Test void pathTF() { assertEquals(1, analyzer.countPositive(new int[]{1, 0})); }
    @Test void pathFT() { assertEquals(1, analyzer.countPositive(new int[]{-1, 2})); }
    @Test void pathFF() { assertEquals(0, analyzer.countPositive(new int[]{0, -2})); }
}
