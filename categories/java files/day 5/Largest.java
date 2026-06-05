
import java.util.Scanner;

public class Largest{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
    
         int lar=0;
         while(num>0){
            if(num%10>lar){
                lar=num%10;
            }
            num=num/10;
         }
         System.out.println(lar);
    }

    
}