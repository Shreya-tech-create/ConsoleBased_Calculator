import java.util.Scanner;

class Task1{
public static void main (String[] args){
    Scanner sc = new Scanner(System.in);
     boolean sum = true;
  
        while (sum) {
            // Menu
            System.out.println("\n--- Calculator ---");
            System.out.println("1. Addition (`+`)");
            System.out.println("2. Subtraction (`-`)");
            System.out.println("3. Multiplication (`*`)");
            System.out.println("4. moduls (`%`)");
            System.out.println("5. Division (`/`)");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

             if (choice == 6) {
                sum = false; 
                System.out.println(" You Choose Exit... Goodbye!");
            } else {
                System.out.print("Enter your first number: ");
                double num1 = sc.nextDouble();

                System.out.print("Enter your second number: ");
                double num2 = sc.nextDouble();

                switch (choice) {
                    case 1:
                        System.out.println("Result is:- " + num1 + " + " + num2 + " = " + (num1 + num2));
                        break;
                    case 2:
                        System.out.println("Result is:- " + num1 + " - " + num2 + " = " + (num1 - num2));
                        break;
                    case 3:
                        System.out.println("Result is:- " + num1 + " * " + num2 + " = " + (num1 * num2));
                        break;
                        case 4:
                        System.out.println("Result is:- " + num1 + " % " + num2 + " = " + (num1 % num2));
                        break;

                    case 5:
                        if (num2 != 0) {
                            System.out.println("Result is:- " + num1 + " / " + num2 + " = " + (num1 / num2));
                        } else {
                            System.out.println("Error!  You Cannot Divided by zero.");
                        }
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
    }
}

