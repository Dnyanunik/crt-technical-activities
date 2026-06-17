//selection Sort...
//value and index....
import java.util.*;

public class SelectionSort{
	
	public static void SelectionSortFunction(int arr[]){
		int size=arr.length;
		
		for(int i=0;i<size-1;i++){
		 	int min=i;
			for(int j=i+1;j<size;j++){
				if(arr[j]<arr[min]){
					min=j;
					
				}
			}
			
			int temp=arr[i];
			arr[i]=arr[min];
			arr[min]=temp;
			
		}
		
	}
		
  
  public static void main(String args[]){
       int arr[]={12,1,23,3,45,5,2,34};
	   int size=arr.length;
	   
	    System.out.println("Before sorted  Array...");
	  for(int i=0;i<size-1;i++){
			System.out.println(arr[i]);
		}
	   
	  SelectionSortFunction(arr);
	  
	  System.out.println("Sorted Array...");
	  for(int i=0;i<size-1;i++){
			System.out.println(arr[i]);
		}
  }

}