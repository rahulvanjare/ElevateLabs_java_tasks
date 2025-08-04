package Taks1;
import java.util.Scanner;

public class Calculator {
	
		public static int add(int a , int b) {
			
			return a + b ;
			
		}
		
		public static int subtract(int a , int b) {
			
			return a - b ;
		}
		
		public static int multiply(int a , int b) {
			
			return a * b;
		}
		
		public static double divide(int a , int b) {
			
			if (b == 0) {
				System.out.println("Canot Divide by Zero");
			}
			
			return a / b;
		}
		
	public static void main(String[] args) {
		Scanner scanner =  new Scanner(System.in);
		
		int choice;
		
		do {
			System.out.println("\n Calculator Option");
			System.out.println("1. Add");
			System.out.println("2. Subtract");
			System.out.println("3. Multiply");
			System.out.println("4. Divide");
			System.out.println("5. Exit");
			System.out.println("Enter Your Choice");
			
			choice = scanner.nextInt();
			
			if (choice == 5) {
                System.out.println("Exiting...");
                break;
            }

            System.out.print("Enter first number: ");
            int num1 = scanner.nextInt();
            System.out.print("Enter second number: ");
            int num2 = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Result: " + add(num1, num2));
                    break;
                case 2:
                    System.out.println("Result: " + subtract(num1, num2));
                    break;
                case 3:
                    System.out.println("Result: " + multiply(num1, num2));
                    break;
                case 4:
                    System.out.println("Result: " + divide(num1, num2));
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        scanner.close();
    }
}