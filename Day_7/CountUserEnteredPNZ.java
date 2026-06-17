//W A program to enter the numbers till the user wants and the end it 
//should display the count positive integer ,negative and zeros entered;

import java.util.*;

class CountUserEnteredPNZ{

public static void countFunctinPNZ(int arr[],int size){
	
	int countp=0,countn=0,countz=0;
	for(int i=0;i<size;i++){ 
     if(arr[i]==0){
	  countz++;
	 }else if(arr[i]<0){
		 countn++;
	 }else{
	   countp++;
	 }
  }
  System.out.println("Positive number entered "+countp);
   System.out.println("Negative number entered "+countn);
    System.out.println("zero  entered "+countz);
	
}

public static void main(String args[]){
		
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter a size of number do you want to insert...");
  int size=sc.nextInt();
   int arr[]=new int[size];
   System.out.println("Enter a "+size+"Elements..");
  for(int i=0;i<size;i++){ 
   arr[i]=sc.nextInt();
  }
 countFunctinPNZ(arr,size);

}

}