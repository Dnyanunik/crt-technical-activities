//2D Array Question's
//Print the spiral order matrix as output for a given matrix of numbers. 
import java.util.*;

class TwoDArrays{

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
  
System.out.println("Enter a key to serach in 2d array");
   int key=sc.nextInt();
   
   for(int i=0;i<rows;i++){
   for(int j=0;j<col;j++){
     if(numbers[i][j]==key){
	 System.out.println("key found at location in two D array ["+i+" "+j+"]");
	 }
   }
   System.out.println();
  }
}

}