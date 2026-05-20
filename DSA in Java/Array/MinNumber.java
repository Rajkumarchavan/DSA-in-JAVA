package Array;
import java.util.Scanner;
public class MinNumber {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the size of the Array: ");
    int n=sc.nextInt();
    int[] arr=new int[n];
    System.out.print("Enter Array: ");
    for(int i=0;i<n;i++)
      arr[i]=sc.nextInt();
    int min = arr[0];
      for(int i=0;i<arr.length;i++)
        if(min>arr[i]) min = arr[i];
      System.out.println("minimum number is: "+ min);
    sc.close();
  }
}
