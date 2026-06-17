//Find Maximum Element

import java.util.*;

class TwoDArraysFindALargestElement{

public static void main(String args[]){

 Scanner sc=new Scanner(System.in);
 int rows=sc.nextInt();
 int col=sc.nextInt();
 
 int  numbers[][]=new int[rows][col];
 //input for all element 
 //i=0 input for all 
  for(int i=0;i<rows;i++){
   for(int j=0;j<col;j++){
    numbers[i][j]=sc.nextInt();
   }
  }
  
  for(int i=0;i<rows;i++){
   for(int j=0;j<col;j++){
    System.out.print(numbers[i][j]+" ");
   }
   System.out.println();
  }
  

  int large=numbers[0][0]; 
  int minimum=numbers[0][0];  
   for(int i=0;i<rows;i++){
   for(int j=0;j<col;j++){
	   if(numbers[i][j]>large){
		   large=numbers[i][j];
	   }
	   
	    if(numbers[i][j]<minimum){
		   minimum=numbers[i][j];
	   }
   }
   
  }
  System.out.println("Largest element in 2D array "+large);
  System.out.println("Minimum element in 2D array "+minimum);
}

}