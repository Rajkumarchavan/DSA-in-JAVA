package Array;
public class SecondMax{
public static void main(String[] args){
  int[] arr = {10,20,34,2,10,8};
  
  int max = arr[0];
  int smax = arr[0]; //second max
  for(int i=0;i<arr.length;i++){
  if(arr[i]>max) max=arr[i];
}
  for(int i=0;i<arr.length;i++){
    if(arr[i]>smax && arr[i]!=max)
      smax = arr[i];
  }
  System.out.println("The maximum number is : "+ max);
  System.out.println("The second maximum number is : "+ smax);
}
}