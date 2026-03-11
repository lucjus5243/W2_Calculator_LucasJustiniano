import java.util.Scanner;

public class InputHandler {

    Scanner scanner = new Scanner(System.in);

    public int getUserChoice() {
        System.out.print("Enter your choice: ");
        return scanner.nextInt();
    }

    public double getNumber(String message) {
        System.out.print(message);
        return scanner.nextDouble();
    }

}
