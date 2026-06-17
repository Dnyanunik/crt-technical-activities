//Print the spiral order matrix as output for a given matrix of numbers. 


import java.util.*;

class SpiralOrderMatrixTraversal{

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
  
  int top=0;
  int left=0;
  int right=col-1;
  int bottom=rows-1;
  
  while(top<=bottom && left<=right){
	 
	   // Top row
	 for (int i = left; i <=right; i++) {
                System.out.print(numbers[top][i] + " ");
         }
       top++;

  // Right column
        for (int i = top; i <= bottom; i++) {
                System.out.print(numbers[i][right] + " ");
           }
           right--;	 

   // Bottom row
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(numbers[bottom][i] + " ");
                }
                bottom--;
            }
		      // Left column
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(numbers[i][left] + " ");
                }
                left++;
            }
  
  }
  
 
}

}