package ua.goit;

public class Main {
    static void main() {
        SumCalculator calculator = new SumCalculator();
        int result = calculator.sum(5);
        IO.println("Sum of numbers from 1 to 5 is: " + result);
    }
}
