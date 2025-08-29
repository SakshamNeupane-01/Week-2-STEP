import java.util.Scanner;

public class StringPerformanceTest {

    // Method to test String concatenation
    public static Result testStringConcat(int iterations) {
        long start = System.currentTimeMillis();

        String str = "";
        for (int i = 0; i < iterations; i++) {
            str += "abc";
        }

        long end = System.currentTimeMillis();
        return new Result("String Concatenation (+)", end - start, str.length());
    }

    // Method to test StringBuilder
    public static Result testStringBuilder(int iterations) {
        long start = System.currentTimeMillis();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append("abc");
        }

        long end = System.currentTimeMillis();
        return new Result("StringBuilder", end - start, sb.length());
    }

    // Method to test StringBuffer
    public static Result testStringBuffer(int iterations) {
        long start = System.currentTimeMillis();

        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sb.append("abc");
        }

        long end = System.currentTimeMillis();
        return new Result("StringBuffer", end - start, sb.length());
    }

    // Method to display results in a table
    public static void displayResults(Result... results) {
        System.out.printf("%-25s%-20s%-20s%n", "Method Used", "Time Taken (ms)", "Final String Length");
        System.out.println("---------------------------------------------------------------");
        for (Result r : results) {
            System.out.printf("%-25s%-20d%-20d%n", r.method, r.timeTaken, r.finalLength);
        }
    }

    // Result class to hold performance data
    static class Result {
        String method;
        long timeTaken;
        int finalLength;

        Result(String method, long timeTaken, int finalLength) {
            this.method = method;
            this.timeTaken = timeTaken;
            this.finalLength = finalLength;
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of iterations (e.g. 1000, 10000, 100000): ");
        int iterations = scanner.nextInt();

        Result concatResult = testStringConcat(iterations);
        Result builderResult = testStringBuilder(iterations);
        Result bufferResult = testStringBuffer(iterations);

        displayResults(concatResult, builderResult, bufferResult);
    }
}
