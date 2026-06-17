//Find a missing number in array..
import java.util.*;

class MissingNumber{

 public static void main(String args[]){
 
  int arr[]={0,1,2,3,5,6};
  
  int sum=0;
  for(int i=0;i<arr.length;i++)
    sum=sum+arr[i];
 
 
 int totalSum=arr.length*(arr.length+1)/2;
 int missingnumber=totalSum-sum;
 
 System.out.println("MissingNumber is "+missingnumber);

}
}