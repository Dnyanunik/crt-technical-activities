//Queue Program ....menu driven 
//reverse queue using stack...

import java.util.*;

public class QueueProgram
{
	
 int front=0;
 int rear=-1;
 final int CAPACITY;
 int queue[];
 
 QueueProgram(int size){
	int front=0;
    int rear=-1;
	 CAPACITY=size;
	 queue=new int[CAPACITY];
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
 
 public void enqueue(int data){
	 
	 if(isFull()){
		 System.out.println("QUeue is Full");
	 }else{
	 ++rear;
	 queue[rear]=data;
	 System.out.println(data+"is enqueue");
	 }
 }
 public void dequeue(){
	 if(isEmpty()){
		System.out.println("Queue is Empty.."); 
	 }else{
        int data=queue[front];
		
		//deletion shifting logic ..
		 for(int i=1;i<=rear;i++){
			 queue[i-1]=queue[i];
		 }
		 System.out.println(data+"is dequeue");
          --rear;
        		
	 }
 }
 
 public void peek(){
	 
	  if(isEmpty()|| isFull()){
		  System.out.println("queue is empty or full");
	  }else{
		  int data=queue[rear];
		  System.out.println(data+"is a peek rear");
		  int data1=queue[front];
		  System.out.println(data1+"is a peek front");
	  }
 }
 
 public void travse(){
      if(isEmpty()){
		  System.out.println("Quueue is empty..");
	  }else{
		  System.out.println();
		  for(int i=0;i<=rear;i++){
			  System.out.print(queue[i]+"\t");
		  }
	  }
 }
 
public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("Enter the size of queue:");
		int size=sc.nextInt();
		QueueProgram obj=new QueueProgram(size);
		
		
		System.out.println();
		while(true){
		System.out.println();
			System.out.println("1. enqueue");
				System.out.println("2. dequeue");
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
			 obj.enqueue(data);
			 break;
			 case 2:
			 obj.dequeue();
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