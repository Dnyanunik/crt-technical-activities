//Find a largest number among to number.....
import java.util.*;

class GreatestNumberAmongTwo{

public static void largestNumber(int num1,int num2){
   if(num1==num2){
    System.out.println("Number are same..");
   }else if(num1>num2){
   System.out.println("Num1 are greater..");
   }else{
   System.out.println("Num2 are greater..");
   }
}

public static void main(String args[]){
		
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter a first number...");
  int num1=sc.nextInt();
   System.out.println("Enter a second number...");
  int num2=sc.nextInt();
  
 largestNumber(num1,num2);

}

}