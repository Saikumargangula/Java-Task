import java.util.*;
public class convert{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String  ");
        String s1=sc.next();
        int s=Integer.parseInt(s1);
        System.out.println("String to int conversion is : "+s);
        System.out.print("Enter an integer ");
        int n=sc.nextInt();
        String s2=Integer.toString(n);
        System.out.println("int to String conversion is : "+s2);

    }
}