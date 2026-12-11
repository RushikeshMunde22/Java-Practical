// Practical-1
// Write a program to develop calculator for arithmetic operations (Use concept of switch case, do-while loop)  

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n1.Add 2.Sub 3.Mul 4.Div 5.Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            if (ch == 5) {
                System.out.println("Exiting...");
            } else {
                System.out.print("Enter two numbers: ");
                double a = sc.nextDouble();
                double b = sc.nextDouble();

                switch (ch) {
                    case 1: System.out.println("Ans = " + (a + b)); break;
                    case 2: System.out.println("Ans = " + (a - b)); break;
                    case 3: System.out.println("Ans = " + (a * b)); break;
                    case 4:
                        if (b != 0) System.out.println("Ans = " + (a / b));
                        else System.out.println("Cannot divide by 0");
                        break;
                    default: System.out.println("Invalid choice");
                }
            }
        } while (ch != 5);

        sc.close();
    }
}
