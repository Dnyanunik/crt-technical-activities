//MergeSort Problem
//Linked list Representaion of stack
import java.util.*;

class MergeSortProgram{
	 public static void MergeSortFunction(int arr[],int low,int high){
		 int mid=(low+high)/2;
		 
		 if(low>=high) return; 
		 MergeSortFunction(arr,low,mid);
		 MergeSortFunction(arr,mid+1,high);
		 merge(arr,low,mid,high);	 
	 }
	 public static void merge(int arr[],int low,int mid,int high){
		 
		 int left=low;
		 int right=mid+1;
		 //temporary array....
		   ArrayList<Integer> temp = new ArrayList<>();

		 
		 //comparing and add in shorting array elements
		 while(left<=mid && right<=high){
			 if(arr[left]<=arr[right]){
				 temp.add(arr[left]);
				 left++;
			  }else{
				  temp.add(arr[right]);
				  right++;
			  }
		 }
		 
		 while(left<=mid){
			 temp.add(arr[left]);
			 left++;
		 }
		 while(right<=high){
		 temp.add(arr[right]);
          right++;		 
		 }
		 
		 for(int i=low;i<=high;i++){
			 arr[i]=temp.get(i-low);
		 }
		 
	 }
	
    
	public static void main(String args[]){
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Size of an array do you want to insert");
		int size=sc.nextInt();
		
		int[] arr=new int[size];
		System.out.println("Enter a array Elements..");
		for(int i=0;i<size;i++){
			 arr[i]=sc.nextInt();
		}
		
		System.out.println("Before Sorting array elements..");
		for(int i=0;i<size;i++){
			 System.out.println(arr[i]);
		}
		
		
		int low=0;
		int high=size-1;
		MergeSortFunction(arr,low,high);
	
	System.out.println("After Sorting array elements..");
		for(int i=0;i<size;i++){
			 System.out.println(arr[i]);
		}
		
		
	}
}