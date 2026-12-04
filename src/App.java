
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        CalculationType state = CalculationType.None;
        boolean keepCalculating = true;
        Scanner scanner = new Scanner(System.in);
        while (keepCalculating) {
           
           switch(state) {
            case CalculationType.Addition -> {
                System.out.println("Enter the first number:");
                int input = scanner.nextInt();
                System.out.println("Enter the second number:");
                int input2 = scanner.nextInt();
                int answer = input + input2;
                System.out.println("The answer equals: " + answer);
                state = CalculationType.None;
            }
            case CalculationType.Subtraction -> {
                System.out.println("Enter the first number:");
                int input = scanner.nextInt();
                System.out.println("Enter the second number:");
                int input2 = scanner.nextInt();
                int answer = input - input2;
                System.out.println("The answer equals: " + answer);
                state = CalculationType.None;
            }
            case CalculationType.Multiplication -> {
                System.out.println("Enter the first number:");
                int input = scanner.nextInt();
                System.out.println("Enter the second number:");
                int input2 = scanner.nextInt();
                int answer = input * input2;
                System.out.println("The answer equals: " + answer);
                state = CalculationType.None;
            }
            case CalculationType.Division -> {
                System.out.println("Enter the first number:");
                int input = scanner.nextInt();
                System.out.println("Enter the second number:");
                int input2 = scanner.nextInt();
                int answer = input / input2;
                System.out.println("The answer equals: " + answer);
                state = CalculationType.None;
            }
            case CalculationType.Quit -> {
                keepCalculating = false;
                scanner.close();
            }
            case CalculationType.None -> {
                System.out.println("What type of calculation do you want to do? \n1) Addition \n2)Subtraction \n3) Multiplication \n4) Division \n5) Quit Program \nEnter a value:");
                String input = scanner.next();
                if(input.equals("1")) {
                    state = CalculationType.Addition;
                }
                if(input.equals("2")) {
                    state = CalculationType.Subtraction;
                }
                if(input.equals("3")) {
                    state = CalculationType.Multiplication;
                }
                if(input.equals("4")) {
                    state = CalculationType.Division;
                }
                if (input.equals("5")) {
                    state = CalculationType.Quit;
                }
            }
            default -> {
                System.out.println("Error Occured");
                state = CalculationType.None;
            }
           }
        }
        
    }
    public enum CalculationType {
        Addition,
        Subtraction,
        Multiplication,
        Division,
        Quit,
        None;
    }
}
