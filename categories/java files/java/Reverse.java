
import java.util.Scanner;

public class Reverse{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        reverse(num);
    }
    public static void reverse(int num){
    
        while(num>0){
           int rer=num % 10;
            System.out.print(rer);
            num=num/10;
        }
      
    }
}

    