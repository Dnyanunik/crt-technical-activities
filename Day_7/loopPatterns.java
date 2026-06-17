//forloop 

import java.util.*;

class loopPatterns{


public static void main(String args[]){

  int n=5;
  /*
  for(int i=1;i<=n;i++){ 

    for(int k=1;k<=n-i;k++){
		System.out.print(" ");
	}
		  
	  for(int j=1;j<=i;j++){
		  //n-i spaces and then *
		  System.out.print("*");
		  
	  }
	  System.out.println();
  }
 */
  int sum=0;
  for(int i=1;i<=n;i++){ 
	  
	  for(int j=1;j<=i;j++){
		  //n-i spaces and then *
		  sum=i+j;
		   if(sum%2!=0){
			   System.out.print("0"+" ");
		   }else{
			   System.out.print("1"+" ");
		   }
		   
	  }
	  System.out.println();
  }
 
}

}