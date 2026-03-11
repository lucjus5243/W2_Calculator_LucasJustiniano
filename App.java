/**
 * Lucas Justiniano
 * Project Week 2 - Software Design and Control Statements
 * Calculator Application
 */

public class App {

    public static void main(String[] args) {

        InputHandler input = new InputHandler();
        Calculator calculator = new Calculator();

        int choice;
        double num1, num2, result;

        System.out.println("Lucas Justiniano - Week 2 Project - Calculator");
        System.out.println("Welcome to the calculator program.");

        do {

            System.out.println("\nCalculator Menu");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Quit");

            choice = input.getUserChoice();

            switch (choice) {

                case 1:
                    num1 = input.getNumber("Enter first number: ");
                    num2 = input.getNumber("Enter second number: ");
                    result = calculator.addNumbers(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                case 2:
                    num1 = input.getNumber("Enter first number: ");
                    num2 = input.getNumber("Enter second number: ");
                    result = calculator.subtractNumbers(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                case 3:
                    num1 = input.getNumber("Enter first number: ");
                    num2 = input.getNumber("Enter second number: ");
                    result = calculator.multiplyNumbers(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                case 4:
                    num1 = input.getNumber("Enter first number: ");
                    num2 = input.getNumber("Enter second number: ");

                    if (num2 == 0) {
                        System.out.println("Error: Cannot divide by zero.");
                    } else {
                        result = calculator.divideNumbers(num1, num2);
                        System.out.println("Result: " + result);
                    }

                    break;

                case 5:
                    System.out.println("Thank you for using the calculator.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");

            }

        } while (choice != 5);

    }
}