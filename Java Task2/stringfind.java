
import java.util.*;
public class stringfind{
    public static void main(String[] args){
        Scanner sc=new  Scanner(System.in);
        System.out.print("enter the no.of elements in  string array :");
        int n=sc.nextInt();
         String str[]=new String[n];
        System.out.println("enter the string array elements :");
         for(int i=0;i<n;i++)
        {
            str[i]=sc.next();
        }
        System.out.print("enter the String u want to find :");
        String temp=sc.next(); 
        int c=0; 
        for(int i=0;i<n;i++)
        {
            if(str[i].equalsIgnoreCase(temp))
            {
                c++;
                break;
            }
        }
        if(c==1)
        {
            System.out.println("String found");
        }
        else
        {
            System.out.println("String not found");
        }

       
    }
}