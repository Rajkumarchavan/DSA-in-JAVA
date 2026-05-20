package Array;
import java.util.Scanner;
public class SumofArray {
  public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size of the array");
    int n = sc.nextInt();
    int[] arr = new int[n];
    System.out.println("Enter the array:");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();

    }
    System.out.println("Sum of the array is:");
    int sum=0;
    for(int i=0;i<n;i++){
      sum += arr[i];
    }
      System.out.println(sum+"");
    sc.close();
}
}