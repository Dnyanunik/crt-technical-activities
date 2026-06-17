//Reverse queue using stack...
/*we need a stack to insert a queue element and reverse it back to the it's own position*/

import java.util.*;

public class ReverseQueueUsingStack{

    int top=-1;
	int rear=-1;
	int front=0;
	final int CAPACITY;
	int queue[];
	int stack[];
	
	static Scanner sc=new Scanner(System.in);
	static ReverseQueueUsingStack obj;
	 public ReverseQueueUsingStack(int size){
	   
	    CAPACITY=size;
	   queue=new int[size];
	   stack=new int[size];
	  
	}
	
	public boolean isFull(){
	 if(rear==CAPACITY-1){
	   return true;
	 }else{
	  return false;
	 }
	
	}
	public boolean isEmpty(){
	 if(rear==-1){
	 return true;
	 }else{
	 
	 return false;
	 }
	
	}
	
	public boolean isFullStack(){
	 
	 if(top==CAPACITY-1){
	 return true;
	 }else{
	 
	 return false;
	 }
	
	}
	
	public boolean isEmptyStack(){
	 
	 if(top==-1){
	 return true;
	 }else{
	  return false;
	 }
	
	}
	
	public void push(int data){
     
	 if(isFullStack()){
	 System.out.println("Stack is Full");
	 }else{
	  ++top;
	  stack[top]=data;
	 }
	}
	
	public int pop(){
		int data;
	 if(isEmptyStack()){
	  return -1;
	 }else{
	   data=stack[top];
	  --top;
	 }
	 return data;
	}
	
	public void enqueue(){
	  System.out.println("Enter a data you want to insert");
	  int data=sc.nextInt();
	  
	  if(isFull()){
	  System.out.println("Queue is fulll");
	  }else{
	  ++rear;
	  queue[rear]=data;
	  System.out.println(data+"is inserted in queue");
	  }
	}
	public void dequeue(){
	 if(isEmpty()){
		System.out.println("queue is a empty...");
	}else{
      int data=queue[front];
	  
	  //deletion of queue means simply shifting to its right
	   for(int i=1;i<CAPACITY-1;i++){
	     queue[i-1]=queue[i];
	   }
	   rear--;
	   
	   System.out.println(data+" is enqueue");
    }	
	}
	
	public void traverse(){
	  
	  System.out.println("queue are==>");
	  for(int i=0;i<=rear;i++){
	    System.out.print(queue[i]+"\t");
	  }
	}
	
	
	 public void reversequeue(){
	  
	  for(int i=front;i<=rear;i++){
	    int d=queue[i];
		obj.push(d);
	  }
	  
	  for(int i=top;i>=0;i--){
	        int d2=obj.pop();
			queue[front]=d2;
			front++;
	  }
	  
	  System.out.println("reverse are==>");
	  for(int i=0;i<=rear;i++){
	    System.out.print(queue[i]+"\t");
	  }
	  
	  
	  
    }	 
	
	
	

  public static void main(String args[]){
 
  
  System.out.println("Enter a size of stack and same for queue...");
  int size=sc.nextInt();
  
  
  obj=new ReverseQueueUsingStack(size);
 
  while(true){
	  
  System.out.println();
  System.out.println("Selection a operation what you want to done in queue...");
  System.out.println("1. enqueue..");
  System.out.println("2. dequeue..");
  System.out.println("3. reverse queue");
  System.out.println("4. Traverse..");
  System.out.println("0 for exit");
  
  int ch=sc.nextInt();
  
  switch(ch){
   case 0:
    System.exit(1);
	break;
	case 1:
	obj.enqueue();
	break;
	case 2:
	obj.dequeue();
	break;
	case 3:
	obj.reversequeue();
	break;
	case 4:
	obj.traverse();
  break;
  default:
   
   System.out.println("Invalid option please select a proper menu..");
   break;
   }
  }
  
  }





	
	
	}
