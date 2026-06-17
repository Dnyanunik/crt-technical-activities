//Array Insertion program without function
 import java.util.*;


public class ArrayInsertion{
    public static void main(String args[]){
        
        Scanner sc=new  Scanner(System.in);
        
        System.out.println("Enter a size of an Array");
        int size=sc.nextInt();
        
        int arr[]=new int[20];
        
        System.out.println("Enter a elements of array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        
        System.out.println("Enter a key");
        int key=sc.nextInt();
        System.out.println("Enter a location where you want to store");
        int location=sc.nextInt();
        
        for(int i=size-1;i>=location;i--){
            
            arr[i+1]=arr[i];
           
        }
        arr[location]=key;
        size++;
        
         for(int i=0;i<size;i++){
            System.out.println(arr[i]);
        }
        
    }
}