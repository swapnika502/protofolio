
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("veg menu");
        System.out.println("non veg menu");
        System.out.println("enter your mainchoice");
        int mainChoice=sc.nextInt();
        System.out.println("enter subchoice(1 or 2)");
        int subChoice=sc.nextInt();


    
    switch(mainChoice){
        case 1:System.out.println("you selected veg");
    
    switch(subChoice){
        case 1:
            System.out.println("mushroom curry");
            break;
            case 2:
                System.out.println("punner butter masala");
                break;
                default:
                    System.out.println("invalid subchoice");
    }
                    break;
                    case 2:
                        System.out.println("you selected non veg");
                        switch(subChoice){
                            case 1:
                                System.out.println("briyani");
                                break;
                                case 2:
                                    System.out.println("mutton curry");
                                    break;
                                    default:
                                        System.out.println("invalid sub choice of non veg");
                        }
                                        break;
                        
                        default:
                            System.out.println("invalid main choice");
    }
}
}

    

