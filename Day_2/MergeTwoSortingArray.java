//Merge sort...code for a ascending Element...and 
/*
arr1=[1,3,5];
arr2=[2,4,6];
arr3=[]
i=0 j=0; k=0;

//first condition..
while()
 if(arr1[i]<arr2[j]){
 arr3[k]=arr[i];
 i++,k++;
 }else{
  arr3[k]=arr[j];
  j++,k++
 }
 //second condition....
 
 while(arr1.length>i){
   arr3[k]=arr1[i]
   i++,k++
 }
 while(arr2.length>i){
 arr3[k]=arr2[j]
 j++,k++
 
 }
*/


import java.util.*;

public class MergeTwoSortingArray{
	
	public static void MergeTwoSortingArrayFunction(int arr1[],int arr2[]){
	int n1=arr1.length;
	int n2=arr2.length;
	int size=n1+n2;
	int[] arr3=new int[size];
		
		//first condition..
  int i=0,j=0,k=0;
  
 while(i<n1 && j<n2){
 if(arr1[i]<arr2[j]){
 arr3[k]=arr1[i];
 i++;
 }else{
  arr3[k]=arr2[j];
  j++;
 }	
 k++;
}

while(i<n1){
   arr3[k]=arr1[i];
   i++;
   k++;
 }
 while(j<n2){
 arr3[k]=arr2[j];
 j++;
 k++;
 
 }
 
 System.out.println("Sorted element are:...");
 for(int l=0;l<arr3.length;l++){
	 System.out.println(arr3[l]);
 }

}


  
  public static void main(String args[]){

	   
	   int arr1[]={1,2,3};
	   int arr2[]={4,5,6};
	  
	   
	   MergeTwoSortingArrayFunction(arr1,arr2);
	   
	   
	   
	   

}

}