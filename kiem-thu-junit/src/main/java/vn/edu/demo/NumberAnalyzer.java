package vn.edu.demo;

public class NumberAnalyzer {
    /** Đếm số phần tử dương trong mảng gồm đúng 2 số nguyên. */
    public int countPositive(int[] numbers) {
        int count = 0;
        for (int i = 0; i < 2; i++) {
            if (numbers[i] > 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        NumberAnalyzer analyzer = new NumberAnalyzer();
        int[] numbers = {-3, 5};
        System.out.println("So phan tu duong: " + analyzer.countPositive(numbers));
    }
}
