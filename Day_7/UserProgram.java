//Enter the 3 number from a user & make a function to print thier Average..

import java.util.*;

class UserProgram{
 
 public  static void printAverage(int n1,int n2,int n3){
   
    int avg=(n1+n2+n3)/3;
	System.out.println("Average of 3 number"+avg);
 }

public static void main(String args[]){

Scanner sc=new Scanner(System.in);

System.out.println("Enter a first number");
int num1=sc.nextInt();

System.out.println("Enter a second number");
int num2=sc.nextInt();

System.out.println("Enter a third number");
int num3=sc.nextInt();

  printAverage(num1,num2,num3);


}

}