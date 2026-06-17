//Link List in Java
//append and Traversal
//Representation of link list
/*
create,add at end ,add at began,add in between ,add at last,delete ,search
*/
//first address is assign to the head and after words we use to for the next and next

//headNode have a adddress of first node
import java.util.*;

public class LinkList{
	class GetNode{
		int data;
		GetNode next;
		public GetNode(){
			next=null;
		}
	}
	Scanner sc=new Scanner(System.in);
	GetNode head=null;
	int data,key;
	
	public void append(){
	  //under development
	  GetNode newNode=new GetNode();
	   data=sc.nextInt();
	  newNode.data=data;
	  
	  if(head==null){
		  head=newNode;
	  }else{
		  GetNode ptr=head;
		  while(ptr.next!=null){
			  ptr=ptr.next;
		  }
		  ptr.next=newNode;
		  System.out.println(data+"is a append succesfully..");
	  }
	  
	}
	public void traverse(){
		//under development
		 if(head==null){
		  System.out.println("Link list is empty..");
	  }else{
		  GetNode ptr=head;
		  while(ptr!=null){
			   System.out.print(ptr.data+"->");
			  ptr=ptr.next;
		  }

	  }
	}
	public void began(){
		GetNode newNode=new GetNode();
	   data=sc.nextInt();
	  newNode.data=data;
	  
	  if(head==null){
		  head=newNode;
	  }else{
		  GetNode ptr=head;
		  head=newNode;
		 newNode.next=ptr;
		  System.out.println(newNode.data+"is a began succesfully..");
	  }
		
	}
	
	public void addAfter() {

    GetNode newNode = new GetNode();

    System.out.println("Enter data");
    data = sc.nextInt();

    System.out.println("Enter key after which you want to insert");
    key = sc.nextInt();

    newNode.data = data;

    if (head == null) {
        System.out.println("Linked List is empty");
        return;
    }

    GetNode ptr = head;

    // Search for key
    while (ptr != null) {

        if (ptr.data == key) {
            break;
        }

        ptr = ptr.next;
    }

    // Key not found
    if (ptr == null) {
        System.out.println("Key not found");
    } else {

        // Insert after key
        newNode.next = ptr.next;
        ptr.next = newNode;

        System.out.println(newNode.data + " added successfully");
    }
}
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		LinkList obj=new LinkList();
		System.out.println();
		while(true){
		System.out.println();
			System.out.println("1. Append");
				System.out.println("2. Traverse");
				System.out.println("3. Began");
				System.out.println("4. Add After");
					System.out.println("0 exit");
						System.out.println();
		
		int ch=sc.nextInt();
		
		switch(ch){
			 case 0:
			System.exit(0);
			 break;
			 case 1:
			 obj.append();
			 break;
			 case 2:
			 obj.traverse();
			 break;
			 case 3:
			 obj.began();
			 break;
			 case 4:
			 obj.addAfter();
			 break;
			 
		}
		}
		
		
	}
}
