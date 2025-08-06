import java.util.*;
public class majorityele{
    public static void main(String[] args){
        System.out.print("Enter the no of elements:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int c=n/2,not=0;
        for(int i=0;i<n-1;i++)
        {
            int s=0;
            for(int j=i;j<n;j++)
            {
               if(arr[i]==arr[j])
               {
                s++;
               }
            }
            if(s>c)
            {
                System.out.println("The element that occurs more than n/2 times is: " + arr[i]);
                not=1;
            }

        }
        if(not!=1)
        {
            System.out.println("No Majority element");
        }
    }
}