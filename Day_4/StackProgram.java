/*Date=29/05/2026

Stack code in java
*/

import java.util.*;

public class StackProgram
{

 int top=-1;
 final int CAPACITY;
 int stack[];
 
 StackProgram(int size){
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
 public void pop(){
	 if(isEmpty()){
		 System.out.println("Stack is Empty");
	 }else{
		int data=stack[top];
		 --top;
		 System.out.println(data+"is pop");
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
		
		
		System.out.println("Enter the size of stack:");
		int size=sc.nextInt();
		StackProgram obj=new StackProgram(size);
		
		System.out.println();
		while(true){
		System.out.println();
			System.out.println("1. push");
				System.out.println("2. pop");
				System.out.println("3. peek");
				System.out.println("4. travse");
					System.out.println("0 exit");
						System.out.println();
		
		int ch=sc.nextInt();
		
		switch(ch){
			 case 0:
			System.exit(0);
			 break;
			 case 1:
			 System.out.println("Enter a data...");
			 int data=sc.nextInt();
			 obj.push(data);
			 break;
			 case 2:
			 obj.pop();
			 break;
			 case 3:
			 obj.peek();
			 break;
			 case 4:
			 obj.travse();
			 break;
			 
		}
		}
		
		
	}
}