package Loops;
import java.util.Scanner;
public class D {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number:");
    int n= sc.nextInt();
    if(n%5==0)
      System.out.println("Divisible by 5");
    else
      System.out.println("Not divisible by 5.");
    sc.close();
  }
  
}
