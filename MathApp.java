
import java.util.Scanner;
public class MathApp {

    public static void main(String[] args) { 
        Scanner input = new Scanner(System.in);
        int choice; 

    
        do {
            System.out.println("\n*** Math App Menu ***"); 
            System.out.println("1. Addition of two numbers");
            System.out.println("2. Subtraction of two numbers");
            System.out.println("3. Multiplication of two numbers");
            System.out.println("4. Division of two numbers");
            System.out.println("5. Factorial of a number");
            System.out.println("6. Power (x^y)");
            System.out.println("7. Sum of numbers 1 to N");
            System.out.println("8. Check if a number is prime");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: "); 

            
            if (input.hasNextInt()) {
                choice = input.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a number from the menu.");
                input.next(); 
                choice = -1; 
                continue; 
            }

            
            switch (choice) {
                case 1:
                    System.out.print("Enter First Number: ");
                    double add1 = input.nextDouble();
                    System.out.print("Enter Second Number: ");
                    double add2 = input.nextDouble();
                    
                    System.out.println("Result: " + (add1 + add2));
                    break;

                case 2:
                    System.out.print("Enter First Number: ");
                    double sub1 = input.nextDouble();
                    System.out.print("Enter Second Number: ");
                    double sub2 = input.nextDouble();
                    System.out.println("Result: " + (sub1 - sub2));
                    break;

                case 3:
                    System.out.print("Enter First Number: ");
                    
                    int mul1 = input.nextInt();
                    System.out.print("Enter Second Number: ");
                    int mul2 = input.nextInt();
                    System.out.println("Result: " + (mul1 * mul2));
                    break;

                case 4:
                    System.out.print("Enter First Number (Numerator): ");
                    
                    double div1 = input.nextDouble();
                    System.out.print("Enter Second Number (Denominator): ");
                    double div2 = input.nextDouble();
                    
                    if (div2 == 0) {
                        System.out.println("Error: Division by zero is undefined.");
                    } else {
                        System.out.println("Result: " + (div1 / div2));
                    }
                    break;

                case 5:
                    System.out.print("Enter a non-negative integer for factorial (N): ");
                    int n = input.nextInt();
                    
                    if (n < 0) {
                        System.out.println("Error: Factorial of a negative number is not possible!");
                    } else {
                        long fact = 1;
                        int i = 1;
                        while (i <= n) {
                            fact *= i;
                            i++;
                        }
                        
                        System.out.println("Factorial of " + n + " is: " + fact);
                    }
                    break;

                case 6:
                    System.out.print("Enter base (x): ");
                    double base = input.nextDouble();
                    System.out.print("Enter exponent (y): ");
                    double exp = input.nextDouble();
                    double result = Math.pow(base, exp);
                    System.out.println("Result (x^y): " + result);
                    break;

                case 7:
                    System.out.print("Enter N (to calculate sum from 1 to N): ");
                    int num = input.nextInt();
                    int sum = 0;
                    for (int j = 1; j <= num; j++) {
                        sum += j;
                    }
                    System.out.println("Sum of numbers 1 to " + num + " = " + sum);
                    break;

                case 8:
                    System.out.print("Enter a number to check for primality: ");
                    int primeNum = input.nextInt();
                    if (primeNum <= 1) {
                        System.out.println(primeNum + " is NOT a prime number.");
                    } else {
                        boolean isPrime = true;
                        
                        for (int k = 2; k * k <= primeNum; k++) { // Optimized loop condition
                            if (primeNum % k == 0) {
                                isPrime = false;
                                break;
                            }
                        }
                        if (isPrime) {
                            System.out.println(primeNum + " is a prime number.");
                        } else {
                            System.out.println(primeNum + " is NOT a prime number.");
                        }
                    }
                    
                    break;

                case 0:
                    System.out.println("Exiting Math App. Goodbye!");
                    break; 

                default:
                    System.out.println("Invalid choice. Please enter a number between 0 and 8.");
            }
        } while (choice != 0); 

        input.close(); 
    }
}
