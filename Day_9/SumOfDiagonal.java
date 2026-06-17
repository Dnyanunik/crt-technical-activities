//Print Main Diagonal and Sum of Main Diagonal
//Count Even and Odd Numbers

import java.util.*;

class SumOfDiagonal{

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
 
  int sum_d=0;
int count_e=0;
int count_O=0;  
  System.out.println("Diagonal element are=>");
   for(int i=0;i<rows;i++){
   for(int j=0;j<col;j++){
	   if(numbers[i][j]%2==0)
	     count_e++;
	   else
	    count_O++;
       if(i==j){
	   sum_d=sum_d+numbers[i][j];
	   System.out.print(numbers[i][j]+" ");
	   }else
		   System.out.print(" ");
    }
	 System.out.println();
   }
 System.out.println("Sum of Diagonal element "+sum_d);  
 System.out.println("Total even=> "+count_e+"Total odd=> "+count_O);  
}


}