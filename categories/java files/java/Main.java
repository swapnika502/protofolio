import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mainChoice = sc.nextInt();

        switch (mainChoice) {

            case 1:
                System.out.println("Select Student Option:");
                System.out.println("1. Swapna");
                System.out.println("2. Swapna2");
                System.out.print("Enter student choice: ");
                int student = sc.nextInt();

                switch (student) {
                    case 1:
                        System.out.println("Swapna");
                        break;

                    case 2:
                        System.out.println("Swapna2");
                        break;

                    default:
                        System.out.println("Invalid student choice");
                }
                break;

            case 2:
                System.out.println("Select Faculty Option:");
                System.out.println("1. Faculty Add");
                System.out.println("2. Faculty Details");
                System.out.print("Enter faculty choice: ");
                int faculty = sc.nextInt();

                switch (faculty) {
                    case 1:
                        System.out.println("Faculty Add");
                        break;

                    case 2:
                        System.out.println("Faculty Details");
                        break;

                    default:
                        System.out.println("Invalid faculty choice");
                }
                break;

            default:
                System.out.println("Invalid main choice");
        }

        sc.close();
    }
}
