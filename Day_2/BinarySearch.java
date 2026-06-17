//DSA Day 2 
//sorting and searching....
//First topic Searching....linear search and binary search 

import java.util.*;

class BinarySearch{
	
	public static void binarySearch(int arr[],int key){
		int low=0;
		int n=arr.length;
		int high=n-1;
		int loc=0;
		boolean flag=false;
		int mid=(low+high)/2;
		
		while(low<high){
			 mid=(low+high)/2;
			
			if(arr[mid]==key){
				  loc=mid;
				   flag=true;
				   break;
			}else if(key<arr[mid]){
				high=mid-1;
			}else{
				low=mid+1;
			}
			
			
	}
					if(flag==true){
									System.out.println("Element is found at "+mid+"and element is "+arr[mid]);
								}else{
									System.out.println("Element is not found");
								}

}
  
  public static void main(String args[]){
	  Scanner sc=new Scanner(System.in);
	  
	  System.out.println("Enter a size of Array");
	  int size=sc.nextInt();
	  
	   int[] arr=new int[size];
	   
	  System.out.println("Enter a only sorted of Arrays elements");
	  for(int i=0;i<size;i++){
	    arr[i]=sc.nextInt();
	  }
	  
	  System.out.println("Enter a key for searching");
	  int key=sc.nextInt();
	  
	  binarySearch(arr,key);
	  
		  
  }


}
