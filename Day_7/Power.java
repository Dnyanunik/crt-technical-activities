//Two numbers are entered by the user,x and n.Write a
// fucntion to find the value of one number raised to 
//the power of another i.e x to power n

import java.util.*;

class Power{

public static void pow(int x,int n){
int result=1;
   for(int i=0;i<n;i++){
     result=result*x;
   }
   System.out.println(x+" element with a power "+n+"is a=>"+result);
}

public static void main(String args[]){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a element x");
	int x=sc.nextInt();
	System.out.println("Enter a power n");
	int n=sc.nextInt();
	pow(x,n);

}

}
