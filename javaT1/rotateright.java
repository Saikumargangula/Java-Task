import java.util.*;
public class rotateright{
    public static void main(String[] args){
        System.out.print("Enter the no of elements:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the no of times u want to rotate:");
        int k=sc.nextInt();
        for(int i=0;i<k;i++)
        {  
            int temp=arr[n-1];
            for(int j=n-1;j>0;j--)
            {
                 arr[j]=arr[j-1];
            }
            arr[0]=temp;
        }

        for(int x:arr)
        {
            System.out.print(x+" ");
        }
    }
}