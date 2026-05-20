package Loops;
import java.util.Scanner;
public class ProfitLoss {
  public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter cost price:");
    int cp = sc.nextInt();
    System.out.print("Enter a selling price:");
    int sp = sc.nextInt();
    if(sp > cp)
      System.out.println("Profit is "+(sp-cp));
    if(cp > sp)
      System.out.println("Loss is "+(cp-sp));
    if(sp == cp)
      System.out.println("no profit no loss.");
    sc.close();
  }
  
}
