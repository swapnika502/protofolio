
import java.util.Scanner;

public class Amicable{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();

        int sum1=0;
        int sum2=0;
        
        for(int i=1;i<num1;i++){
            if(num1%i==0){    
            System.out.println(i);
             sum1=sum1+i;
            }
        }
        System.out.println(sum1);
         for(int j=1;j<num2;j++){
            if(num2%j==0){
          
            System.out.println(j);
              sum2=sum2+j;
            }
         }
          System.out.println(sum2);
         if(sum1 == num2 && sum2 == num1){
            System.out.println("it is amicable");}
            else{
                System.out.println("it is not amicable");
            }


         }



    }

