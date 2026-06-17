//Sum of Each Row
//Sum of Each Column


import java.util.*;

class SumOfEachRowAndColumn{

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
  

  int sum_row=0;
  int sum_colum=0;  
  int minimum=numbers[0][0];  
   for(int i=0;i<rows;i++){
   for(int j=0;j<col;j++){
	   sum_row=sum_row+numbers[i][j];
	  
	   
	    sum_colum=sum_colum+numbers[j][i];
	  
    }
    System.out.println("Row "+i+" Sum=> "+sum_row);
	sum_row=0;
	 System.out.println("Colum "+i+" Sum=> "+sum_colum);
	 sum_colum=0;
   }
}

}