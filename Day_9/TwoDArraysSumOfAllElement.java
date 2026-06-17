//Sum of All Elements
import java.util.*;

class TwoDArraysSumOfAllElement{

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
  

  int sum=0;   
   for(int i=0;i<rows;i++){
   for(int j=0;j<col;j++){
    
	  sum=sum+numbers[i][j];
	
   }
   
  }
  System.out.println("Sum of all element in array "+sum);
}

}