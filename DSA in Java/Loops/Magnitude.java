package Loops;
import java.util.Scanner;

public class Magnitude {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number:");
    int n = sc.nextInt();
    if(n>0 && n<69)
      System.out.println("is smaller than 69");
    else if(n==69)
      System.out.println("is equal to 69");
    else
      System.out.println("is greater than 69");
    sc.close();
  }
  
}
