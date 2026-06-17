//Doubly link list Program is here..

import java.util.*;

public class DoublyLinkListProgram{

   
    GetNode head=null;
   
   public class GetNode{
     
     GetNode prev;
	 int data;
     GetNode next; 
	 public GetNode(int key){
	 //intialization of node
	 data=key;
	 prev=null;
	 next=null;
	 }
   
   }
   
   public void insertAtend(int data){
   
     GetNode newnode=new GetNode(data);
	  
      if(head==null){
		head=newnode;
	}else{
     
     GetNode ptr=head;
	 
	 while(ptr.next!=null){
		 ptr=ptr.next;
	 }
	 ptr.next=newnode;
	 newnode.prev=ptr;
	}     
     System.out.println("Node inserted successfully..");
   }
   
   
   public void insertAtbegin(int data){
	   
    GetNode ptr=head;
	GetNode newnode=new GetNode(data);
	
	 if(head==null){
		head=newnode;
	}else{
    head=newnode;
    head.next=ptr;
    ptr.prev=head;
	}
    System.out.println("Data inserted at began successfullly..");
   }
   
   public void traversefromstarttoend(){
	   
	GetNode ptr=head;
	
	if(head==null){
	System.out.println("Linked List is empty..");
	 return;
	}
	
	 while(ptr!=null){
		 System.out.print(ptr.data+"->");
		 ptr=ptr.next;
	 }
	 System.out.println();
  }
  
  public void traversefromendtostart(){
	  
	GetNode ptr=head;
    
    while(ptr.next!=null){
      ptr=ptr.next;
	}
    while(ptr.prev!=null){
     System.out.print(ptr.data+"->");
	 ptr=ptr.prev;
	}
	System.out.print(ptr.data+"->");
    System.out.println();	
   }
   
   public void deletionNode(int key){
	   GetNode ptr=head;
	   int flag=-1;
	   if(head==null){
		   System.out.println("Link list is a empty..");
	     return;
	   }
	   
	   while(ptr!=null){
		   
		    if(key==ptr.data){
		    flag=1;
			break;	 
			}
			ptr=ptr.next;
	   }
	   
	   if(flag==-1){
		   System.out.println("Data not found we can't delete it..");
		   return;
	   }
	   
	   //
	   if(ptr==head){
		   
		   head=head.next;
		   
		   if(head!=null){
			   head.prev=null;
		   }
	   }else if(ptr.next==null){
		   ptr.prev.next=null;
	   }else{
		   GetNode temp=ptr;
		   temp=ptr.prev; 
		   temp.next=ptr.next;
		   ptr=ptr.next; 
		   ptr.prev=temp;  
	   }
	   
	   System.out.println("Element is deleted successfullly..");
	   
	   
   }
   
   public void deleteAll(){
	   
	    GetNode ptr=head;
	   if(head==null){
		   System.out.println("Link list is a empty..");
	     return;
	   }
	   head=null;
	   System.out.println("All element are deleted..");
	   
	   
   }
   
  
  
  public static void main(String args[]){
        
		Scanner sc=new Scanner(System.in);
		
		/*Menu for doubly link list operation
		operation of doubly link list
		Insertion at Beginning
		Insertion at End
		Deletion
		
		*/
		
		//Calling a object to call a function....
	DoublyLinkListProgram obj=new DoublyLinkListProgram();
	
	
	while(true){
		
	System.out.println("------------------Menu-------------------------------------------");
	System.out.println("0 for exit");
	System.out.println("1 Insertion at End");
	System.out.println("2 Insertion at began");
	System.out.println("3 traverse from start to end ");
	System.out.println("4.Traverse form end to start(reverse)");
	System.out.println("5 Deletion...of node using specific delement");
	System.out.println("6 Delete all element in linkList..");
	
	
	
	System.out.println("Enter a menu which opertion do you want to perform");
	int ch=sc.nextInt();
	
	switch(ch){
	    case 0:
		System.exit(1);
		break;
		case 1:
		System.out.println("Enter a Data do you want to insert..");
		int data=sc.nextInt();
		obj.insertAtend(data);
		break;
	    case 2:
		System.out.println("Enter a Data do you want to insert..");
		int data1=sc.nextInt();
		obj.insertAtbegin(data1);
		break;
		case 3:
      	obj.traversefromstarttoend();
		break;
		case 4:
	     obj.traversefromendtostart();
		break;
		case 5:
		System.out.print("Enter a key do you want to delete..");
		int key=sc.nextInt();
		obj.deletionNode(key);
		break;
		case 6:
		obj.deleteAll();
		break;
		default:
		System.out.println("Please enter a correct menu number....try again...");
	   
	}
	
	}
	}  
    
  
  
  }
