//sum of adjacent distances

import java.util.*;

class AdjacentDistaneces{


public static void main(String args[]){
 
 int arr[]={10,11,7,12,14}; 
  int sum=0;
  int sub=0;
  int distance=0;
  for(int i=1;i<arr.length;i++){
     sub=(arr[i-1]-arr[i]);
	  distance=Math.abs(sub);
	 sum=sum+distance;
  }
  System.out.println("distance with sum of all adjacent in array:: "+sum);


}


}