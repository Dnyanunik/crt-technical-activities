import java.util.*;

public class Functions{

public static int fact(int num){
int fact=1;
 if(num<=0){
 System.out.println("Invalid number");
  System.exit(1);
 }
 for(int i=1;i<=num;i++){
  fact=fact*i;
 }
 return fact;
}

public static void main(String args[]){
Scanner sc=new Scanner(System.in);
 System.out.println("Enter a number..");
 int num=sc.nextInt();
 
  int result=fact(num);
  System.out.println("Factorial of"+num+" is "+result);
}
}