import java.util.Scanner;

public class Sub {
    public static int sub(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int b = scanner.nextInt();
        System.out.println("Difference of two numbers is: " + sub(a, b));
        
        scanner.close();
    }

}
