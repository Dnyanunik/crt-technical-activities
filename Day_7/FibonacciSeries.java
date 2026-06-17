//fibonacci number

import java.util.*;

class FibonacciSeries{

public static void fibonacci(int n){
  int a=0,b=1,c=0;
  System.out.println("fibonacci series..=>");
   if(n>=1) System.out.print(a+" ");
   if(n>=2)  System.out.print(b+" ");
  for(int i=3	;i<=n;i++){
	  c=a+b;
	  System.out.print(c+" ");
	  a=b;
	  b=c;
	  
  }
}

public static void main(String args[]){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number..");
	int n=sc.nextInt();
	fibonacci(n);

}

}
