import java.util.*;
public class jagged{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no.of rows : ");
        int r=sc.nextInt();
        int arr[][]=new int[r][];
        for(int i=0;i<r;i++)
        {
            System.out.print("Enter the no.of elements in row "+(i)+" : ");
            int c=sc.nextInt();

            arr[i]=new int[c];

            for(int j=0;j<c;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("The jagged array is : ");
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}