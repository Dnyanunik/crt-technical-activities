//question on stack reverse array using stack
//int arr=[1,2,3,4,5]



import java.util.*;

public class StackProgram2
{

 int top=-1;
 final int CAPACITY;
 int stack[];
 
 StackProgram2(int size){
	 top=-1;
	 CAPACITY=size;
	 stack=new int[CAPACITY];
 }
 
 public boolean isFull(){
	 if(top==CAPACITY-1){
		 return true;
	 }else{
		 return false;
	 }
 }
 public boolean isEmpty(){
	 if(top==-1){
		 return true;
	 }else{
		 return false;
	 }
	 
 }
 
 public void push(int data){
	 if(isFull()){
		 System.out.println("Stack is fulll");
	 }else{
		 ++top;
		 stack[top]=data;
		 System.out.println(data+"is pushed");
	 }
 }
 public int pop(){
	 if(isEmpty()){
		return -1;
	 }else{
		int data=stack[top];
		 --top;
		 return data;
	 }
 }
 public void peek(){
	 if(isEmpty() || isFull()){
		 System.out.println("Stack is Empty or Full may be..");
	 }else{
		 int data=stack[top];
		 System.out.println(data+"is peek data");
	 }
 }
 
 public void travse(){
      if(isEmpty()){
		  System.out.println("Stack is Empty..");
		  
	  }else{
	   for(int i=top;i>=0;i--){
		   System.out.println(stack[i]);
	   }
	  }
 }
 
public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		
		
		
		
     int arr[]={1,2,3,4,5};
	 StackProgram2 obj=new StackProgram2(arr.length);
	 
	  System.out.println("Array is..");
	  for(int i=0;i<arr.length;i++){
		System.out.println(arr[i]);
	 }
	 
	 for(int i=0;i<arr.length;i++){
		 obj.push(arr[i]);
	 }
	 
	 for(int i=0;i<arr.length;i++){
		 arr[i]=obj.pop();
		 if(arr[i]==-1){
			 System.out.println("Stack is empty..");
		 }
	 }
	 
	 ///REverse array is...
	 System.out.println("reverse array is..");
	  for(int i=0;i<arr.length;i++){
		System.out.println(arr[i]);
	  }
}
}