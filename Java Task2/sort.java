import java.util.*;
public class sort{
    public static void main(String[] args){
        System.out.print("enter the no.of elements in array and string array :");
        Scanner sc=new  Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int [n];
        System.out.println("enter the elements in array :");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
        
            for(int j=0;j<n;j++)
            {
                if(arr[i]<arr[j])
                {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;

                }
            }
        }
        System.out.println("sorted array is :");
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        String str[]=new String[n];
        System.out.println("enter the string array elements :");
        

        for(int i=0;i<n;i++)
        {
            str[i]=sc.next();
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(str[i].compareTo(str[j])<0)
                {
                    String temp=str[i];
                    str[i]=str[j];
                    str[j]=temp;
                }
            }
        }
        System.out.println("sorted string array is :");
                for(String x:str)
                {
                    System.out.print(x+" ");
                }
    }
}