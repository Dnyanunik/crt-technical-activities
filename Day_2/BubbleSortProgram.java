//Bubble sort program is here..........
//it check a every pass to sort a element
/*
logic building ..

*/
import java.util.*;

public class BubbleSortProgram{
	
	public static void BubbleSort(int arr[]){
		int size=arr.length;
		
		for(int i=0;i<size-1;i++){
			for(int j=0;j<size-i-1;j++){
				
				if(	arr[j]>arr[j+1]){
				int temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
				}
			}
		}
		
	}
		
  
  public static void main(String args[]){
       int arr[]={12,1,23,3,45,5,2,34};
	   int size=arr.length;
	   
	    System.out.println("Before sorted  Array...");
	  for(int i=0;i<size-1;i++){
			System.out.println(arr[i]);
		}
	   
	  BubbleSort(arr);
	  
	  System.out.println("Sorted Array...");
	  for(int i=0;i<size-1;i++){
			System.out.println(arr[i]);
		}
  }

}