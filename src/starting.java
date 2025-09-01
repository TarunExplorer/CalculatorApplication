import java.util.Scanner;

public class starting {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello User, Welcome to the calculation application");

        Thread.sleep(2000);
        System.out.println("Select one of the following:");
        System.out.println("For Addition enter '1'");
        System.out.println("For Subtraction enter '2'");
        System.out.println("For Multiplication enter '3'");
        System.out.println("For Division enter '4'");

        System.out.println("Please enter what kind of calculation you need to perform");
        Scanner input = new Scanner(System.in);
        Operations op = new Operations();
        int result =0;
        int n =input.nextInt();
        switch (n){
            case 1:
                System.out.println("You have selected '1' for addition");
                result = op.Addition();
                System.out.println(result);
                break;
            case 2:
                System.out.println("You have selected '2' for subtraction");
                result = op.Subtraction();
                System.out.println(result);
                break;
            case 3:
                System.out.println("You have selected '3' for multiplication");
                result = op.Multiplication();
                System.out.println(result);
                break;
            case 4:
                System.out.println("You have selected '4' for division");
                result = op.Division();
                if (result == 0){
                    System.out.println("Invalid input entered.");
                }
                else {
                    System.out.println(result);
                }
                break;
            default:
                System.out.println("Invalid input");
        }
    }

    void ask(){
        System.out.println("Do you want to continue?");
    }
}
