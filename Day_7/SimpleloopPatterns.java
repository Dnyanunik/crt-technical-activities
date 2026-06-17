//butterfly pattern

import java.util.*;

class SimpleloopPatterns{

public static void main(String args[]){

  int n=4 ;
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
 
 /*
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
 */
 
 //butterfly patterns
 /*
    int total=n+n;
	int total2=0;
	for(int i=0;i<n;i++){
		
	 for(int j=0;j<i+1;j++){
		 System.out.print("*");
	 }
	 
	 total=total-2;
	 for(int k=0;k<total;k++){
		 System.out.print(" ");
	 }
	 for(int l=0;l<i+1;l++){
	   System.out.print("*");
	 }
	 System.out.println();
	}
	
	//reverse
	for(int i=0;i<n;i++){	
	 for(int j=0;j<n-i;j++){
		 System.out.print("*");
	 }
	 

    if(i!=0){
	total2=total2+2;
	 for(int k=0;k<total2;k++){
		 System.out.print(" ");
	 }
	 }
	 
	 for(int l=0;l<n-i;l++){
	   System.out.print("*");
	 }
	 
    System.out.println();
	}
	*/
/*	
	for(int i=1;i<=n;i++){
		
	 for(int j=1;j<=i;j++){
		 System.out.print("*");
	 }
	 int spaces=2*(n-i);
	 for(int k=1;k<=spaces;k++){
		 System.out.print(" ");
	 }
	 for(int l=1;l<=i;l++){
	   System.out.print("*");
	 }
	 System.out.println();
	}
	
	//reverse
	for(int i=n;i>=1;i--){
		
	 for(int j=1;j<=i;j++){
		 System.out.print("*");
	 }
	 int spaces=2*(n-i);
	 for(int k=1;k<=spaces;k++){
		 System.out.print(" ");
	 }
	 for(int l=1;l<=i;l++){
	   System.out.print("*");
	 }
	 System.out.println();
	}
	*/
	
	/*
	//Solid Rombus.

	for(int i=1;i<=n;i++){
		
		//spaces adding here..
		
		for(int k=1;k<=n-i;k++){
			System.out.print(" ");
		}
		
		for(int j=1;j<=n;j++){
			System.out.print("*");
		}
		System.out.println();
	}
	
	*/
	/*
	for(int i=1;i<=n;i++){
		//spaces cha vichar karan ahe atta applya...
	   for(int j=1;j<=n-i;j++){
		   System.out.print(" ");
	   }
	   for(int j=1;j<=i;j++){
		   //inner space..
		   System.out.print(i+" ");
	   }
	  System.out.println();
	}
	*/

/*
	//pallindrome patterns..
	for(int i=1;i<=n;i++){
		//spaces cha vichar karan ahe atta applya...
	   for(int j=1;j<=n-i;j++){
		   System.out.print(" ");
	   }
	   
	   //first half
	   for(int j=i;j>=1;j--){
		   //inner space..
		    
		   System.out.print(j);
	   }
	     for(int j=1;j<=i;j++){
		   //inner space..
		   
		   System.out.print(j);
		 
	   }
	  System.out.println();
	}
	
	*/
	
	//Diamond pattern
	
		for(int i=1;i<=n;i++){
		//spaces cha vichar karan ahe atta applya...
	   for(int j=1;j<=n-i;j++){
		   System.out.print(" ");
	   }
	   
	   //first half
	   for(int j=i;j>=1;j--){
		   //inner space..
		    
		   System.out.print("*");
	   }
	     for(int j=2;j<=i;j++){
		   //inner space..
		   
		   System.out.print("*");
		 
	   }
	  System.out.println();
	}
	
	//reverse
		for(int i=n;i>=1;i--){
		//spaces cha vichar karan ahe atta applya...
	   for(int j=1;j<=n-i;j++){
		   System.out.print(" ");
	   }
	   
	   //first half
	   for(int j=i;j>=1;j--){
		   //inner space..
		    
		   System.out.print("*");
	   }
	     for(int j=2;j<=i;j++){
		   //inner space..
		   
		   System.out.print("*");
		 
	   }
	  System.out.println();
	}
}
}


