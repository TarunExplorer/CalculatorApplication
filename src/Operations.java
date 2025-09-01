import java.util.Scanner;

public class Operations {
    Scanner sc = new Scanner(System.in);

    int Addition(){
        System.out.print("Enter an integer 1: ");
        int a= sc.nextInt();
        System.out.print("Enter an integer 2: ");
        int b= sc.nextInt();
        return (a+b);
    }

    int Subtraction(){
        System.out.print("Enter an integer 1: ");
        int a= sc.nextInt();
        System.out.print("Enter an integer 2: ");
        int b= sc.nextInt();
        return (a-b);
    }

    int Multiplication(){
        System.out.print("Enter an integer 1: ");
        int a= sc.nextInt();
        System.out.print("Enter an integer 2: ");
        int b= sc.nextInt();
        return (a*b);
    }

    int Division(){
        System.out.print("Enter an integer 1: ");
        int a= sc.nextInt();
        System.out.print("Enter an integer 2: ");
        int b= sc.nextInt();
        try{
            return (a/b);
        }
        catch(ArithmeticException e) {
            System.out.println("Division by zero");
            System.out.println("Arithmetic error message: " + e.getMessage());
            return (0);
        }

    }
}
