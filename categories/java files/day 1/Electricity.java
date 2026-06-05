
import java.util.Scanner;

public class Electricity{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the num1");
        int unit=sc.nextInt();
        double bill=0;
    
        if(unit<=100){
            bill=unit*1;
        }
        else if(unit<=200){
             bill= 100+(100-unit)*1.5;

        }
        else{
            bill=100+100*1.5+100*2;
        }
        System.out.println("total bill="+bill);
    }
}