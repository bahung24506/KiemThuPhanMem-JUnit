# Bài tập kiểm thử JUnit

## Chương trình
`NumberAnalyzer.countPositive(int[] numbers)` duyệt đúng 2 phần tử, dùng `for` và `if/else` (nhánh false là trường hợp không vào thân `if`). Quy ước đầu vào: mảng có ít nhất 2 phần tử.

## Chạy chương trình
```bash
javac -d out src/main/java/vn/edu/demo/NumberAnalyzer.java
java -cp out vn.edu.demo.NumberAnalyzer
```
Kết quả với `{-3, 5}`: `So phan tu duong: 1`.

## Chạy JUnit 5
Cài JDK và Maven, sau đó chạy:
```bash
mvn test
```

## Hai GitHub issue cần tạo
1. **Issue 1 – Viết JUnit test đạt statement coverage**: thêm `StatementCoverageTest`; kiểm tra một trường hợp có cả số dương và số không dương để thực thi mọi câu lệnh trong phương thức.
2. **Issue 2 – Viết JUnit test đạt path coverage**: thêm `PathCoverageTest`; bao phủ bốn tổ hợp nhánh của hai vòng lặp: TT, TF, FT, FF.

Lưu ý: path coverage ở đây được giới hạn rõ ràng vì vòng lặp chạy cố định 2 lần. Với vòng lặp có số lần lặp không giới hạn, số đường đi có thể là vô hạn.
