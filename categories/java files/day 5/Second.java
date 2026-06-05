
import java.util.Scanner;

public  class Second{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int lar=-1;
        int secondlar=-1;
        int rem=0;
        while(num>0){
             rem=num%10;
            if(rem>lar){
                lar=rem;
            }
        
            if(rem>secondlar&&rem!=lar){
                secondlar=rem;
            }
            num=num/10;
        }
        System.out.println("second lar number" +"="+secondlar);
    }
}