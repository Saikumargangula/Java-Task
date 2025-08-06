import java.util.*;
public class missingelement{
    public static void main(String[] args){
        System.out.print("Enter the no of elements:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int x=n+1;
        int s=(x*(x+1))/2;
        int sum=0;
        for(int i=0;i<n;i++)
        {
            sum+=arr[i];
        }
        int y=s-sum;
        System.out.println("The missing element is: "+y);
    }
}