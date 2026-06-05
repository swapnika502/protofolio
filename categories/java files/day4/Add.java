
import java.util.Scanner;

public class Add{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num =sc.nextInt();
        System.out.println("sum="+addnumber(num));
    }
    public static int addnumber(int num){
        int sum=0,rem=0;
        while(num>0){
            rem=num%10;
            num/=10;
            sum +=rem;
        }
        return sum;

        }
    }