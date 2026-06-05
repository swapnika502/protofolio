

import java.util.Scanner;

public class Sumfirst{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int num =sc.nextInt();

       System.out.println("sum="+cal(num));

    }
    public static int cal(int num){
        int i=1;
        int sum=0;
        while(i<=num){
            sum +=i;
            i++;     
        }
          
        return sum;

    }
}