package Array;
import java.util.Scanner;
public class MaxNumber {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter size of the array : ");
    int n = sc.nextInt();
    int[] arr = new int[n];
    System.out.print("Enter array : ");
    for(int i=0;i<arr.length;i++)
      arr[i] = sc.nextInt();
    int max = arr[0];
    for(int i=0;i<arr.length;i++)
      if(arr[i] > max) max = arr[i];
    System.out.println("The maximum number is : "+ max);
    sc.close();
  }
}
