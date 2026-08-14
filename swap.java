import java.util.Scanner;
public class swap{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a=");
        int a=sc.nextInt();
        System.out.println("Enter b=");
        int b=sc.nextInt();

        int temp=0;
        temp=a;
        a=b;
        b=temp;

        System.out.println("After swapping\n a="+a+"\n b="+b);

        sc.close();

    }
}