/*	//
	121=>121/10=>12
	12%10
	reload
	
	
	121=>
	1=1*(1+1)
	//binary to decimal
	//decimal to binary
*/
import java.util.*;

class BitmanipulationProgram{
public static void main(String args[]){
  /* 
  //code for get a bit
  int n=5;
   int pos=2;
   int bitmask=1<<pos;
   
   if((bitmask & n)==0){
	System.out.println("bit was zero");   
   }else{
   System.out.println("bit was one");
   }
   */
  
/*  //bit set code
   int n=5;
   int pos=1;
   int bitmask=1<<pos;
   
  int newNumber=bitmask| n;
  System.out.println(newNumber);
   
*/
//clear bit..
 /*int n=5;
   int pos=2;
   int bitmask=1<<pos;
   int notBitmask=~bitmask;
   int newnumber=(n&notBitmask);
   System.out.println(newNumber);
   */
   //update bit's..
   int n=5;
   int temp=n;
   int pos=2 ;
   int bitmask=1<<pos;
   
    if((bitmask & temp)==0){
		int newNumber=bitmask| n;
   System.out.println(newNumber);
   }else{
    	int notBitmask=~bitmask;
    int number=(n&notBitmask);
    System.out.println(number); 
   }
}
}
