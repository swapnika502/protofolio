
import java.util.Scanner;

public class Even{
    public static void main(String[] args) {
        Scanner sc=new  Scanner(System.in);
        System.out.println("enter the num");
        
        int num=sc.nextInt();
        countEvenodd(num);

    }
    public static void countEvenodd(int num){
        int even=0,odd=0;
        while(num>0){
            int digit=num%10;
            if(digit % 2==0){
                even++;
            }
            else{
                odd++;

            }
            num/=10;
        }
        System.out.println("even digit="+even);
        System.out.println("odd digit="+odd);

        }

    }

