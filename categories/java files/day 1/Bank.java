
import java.util.Scanner;



public  class Bank{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter main choice");
        int main=sc.nextInt();
        System.out.println("enter sub choice");
        int sub=sc.nextInt();
        switch(main){
            case 1:
                System.out.println("you are selected staff");
                switch(sub){
                    case 1:
                    System.out.println("approve loan");
                    break;
                    case 2:
                        System.out.println("check the report");
                        break;
                        default:
                            System.out.println("invalid staff opition");
                }
                break;
                case 2:
                    System.out.println("you selected cust");
                    switch(sub){
                        case 1:
                            System.out.println("withdrawal");
                            break;
                            case 2:
                                System.out.println("check the account");
                                break;
                                default:
                                    System.out.println("invalid cust opition");
                    }
                    break;
                    default:
                        System.out.println("invalid main");
        }
    }
}