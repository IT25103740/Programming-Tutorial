public class Calculator {

    // Method to add
    public int add(int a, int b) {
        return a + b;
    }

    // Method to multiply
    public int multiply(int a, int b) {
        return a * b;
    }

    // Method to square
    public int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Expression 1: (3*4 + 5*7)^2
        int part1 = calc.multiply(3, 4);      // 12
        int part2 = calc.multiply(5, 7);      // 35
        int sum1 = calc.add(part1, part2);    // 12 + 35 = 47
        int result1 = calc.square(sum1);      // 47^2
        
        System.out.println("Result 1: " + result1);

        // Expression 2: (4+7)^2 + (8+3)^2
        int sumA = calc.add(4, 7);            // 11
        int squareA = calc.square(sumA);      // 11^2 = 121
        
        int sumB = calc.add(8, 3);            // 11
        int squareB = calc.square(sumB);      // 11^2 = 121
        
        int result2 = calc.add(squareA, squareB); // 121 + 121
        
        System.out.println("Result 2: " + result2);
    }
}