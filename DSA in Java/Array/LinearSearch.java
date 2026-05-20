package Array;
public class LinearSearch {
  public static void main(String[] args){
    
    int[] arr = {10,20,34,56,74,6,28};
  int target= 50;
  boolean flag=false;
  for(int i=0;i<arr.length;i++){
  if(arr[i] == target){
    flag = true;
  break;
}}
    if(flag)
      System.out.println("Target exist in array.");
  else
    System.out.println("Target missing in array.");

  }
  
  }

