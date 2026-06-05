
import java.util.Scanner;

public class Multinumber{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        multinumber(num);
    }
    public static int multinumber(int num){
        for(int i=1;i<=10;i++){
            System.out.println(num + " x " + i +" = "+(num *  i));

        }
        return num;
    }
}