//write a function that takes in the radius as input and returns the circumferences of a circle
//formula c =>2pir

import java.util.*;

class Circumferences{

public static double areaOfCircle(int r){
  double pi=3.14;
 double c=2*pi*r;
 return c;
}

public static void main(String args[]){
		
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter a Radius...");
  int r=sc.nextInt();
  
 double result=areaOfCircle(r);
  
 
 System.out.println("area of Circle "+result);


}

}