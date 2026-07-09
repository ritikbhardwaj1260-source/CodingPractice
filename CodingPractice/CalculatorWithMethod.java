import java.util.Scanner;

public class CalculatorWithMethod {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("\n===== JAVA CALCULATOR =====");

       
        while (true) {
            
        System.out.print("Enter first number: ");
        int num1 = s.nextInt();
        System.out.print("Enter second number: ");
        int num2 = s.nextInt();
            System.out.print("Enter your choice: ");
            int choice = s.nextInt();

            if (choice == 0) {
                System.out.println("Calculator Closed");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.println("Result = " + add(num1, num2));
                    break;
                case 2:
                    System.out.println("Result = " + subtract(num1, num2));
                    break;
                case 3:
                    System.out.println("Result = " + multiply(num1, num2));
                    break;
                case 4:
                    if (num2 != 0) {
                        System.out.println("Result = " + divide(num1, num2));
                    } else {
                        System.out.println("Division by zero is not allowed.");
                    }
                    break;
                case 5:
                    if (num2 != 0) {
                        System.out.println("Result = " + modulus(num1, num2));
                    } else {
                        System.out.println("Division by zero is not allowed.");
                    }
                    break;
                case 6:
                    if (num2 != 0) {
                        System.out.println("Result = " + floorDivision(num1, num2));
                    } else {
                        System.out.println("Division by zero is not allowed.");
                    }
                    break;
                case 7:
                    System.out.println("Result = " + power(num1, num2));
                    break;
                case 8:
                    if (num1 >= 0) {
                        System.out.println("Result = " + squareRoot(num1));
                    } else {
                        System.out.println("Square root of negative number is not possible.");
                    }
                    break;
                case 9:
                    if (num1 >= 0) {
                        System.out.println("Result = " + factorial(num1));
                    } else {
                        System.out.println("Factorial is not defined for negative numbers.");
                    }
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
        s.close();
    } // End of main method

    // Addition
    public static int add(int num1, int num2) {
        return num1 + num2;
    }

    // Subtraction
    public static int subtract(int num1, int num2) {
        return num1 - num2;
    }

    // Multiplication
    public static int multiply(int num1, int num2) {
        return num1 * num2;
    }

    // Division
    public static double divide(int num1, int num2) {
        return (double) num1 / num2;
    }

    // Modulus
    public static int modulus(int num1, int num2) {
        return num1 % num2;
    }

    // Floor Division
    public static int floorDivision(int num1, int num2) {
        return Math.floorDiv(num1, num2);
    }

    // Power
    public static double power(int num1, int num2) {
        return Math.pow(num1, num2);
    }

    // Square Root
    public static double squareRoot(int num1) {
        return Math.sqrt(num1);
    }

    // Factorial
    public static long factorial(int num1) {
        long fact = 1;
        for (int i = 1; i <= num1; i++) {
            fact *= i;
        }
        return fact;
    }
}
