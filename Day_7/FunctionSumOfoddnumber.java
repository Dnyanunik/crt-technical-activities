//write a function to print the sum of all odd  number from 1 to number

import java.util.*;

class FunctionSumOfoddnumber{

 public static int sumFunction(int num){
 int sum=0;
 if(num<0){
 System.out.println("invalid number");
 System.exit(1);
 }else if(num==0){
  System.out.println("number is zero so result is 0");
  return 0;
 }else{
 
 
 for(int i=0;i<num;i++){
  sum=sum+i;
 }
 }
 return sum;
 
 }

public static void main(String args[]){
		
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter number (calcuate sum like 1 to n)");
  int num=sc.nextInt();
  
  int result=sumFunction(num);
  
 
 System.out.println("Sum of all n number is"+result);


}
}