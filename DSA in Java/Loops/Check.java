package Loops;
import java.util.Scanner;
public class Check {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number");
    double n = sc.nextDouble();
    int x = (int)n;
    if(n-x == 0)
      System.out.println("Is a integer");
    else
      System.out.println("Not a integer.");
    sc.close();
  }
}
