//Date=>30/05/2026
/*
Tree Data_Structure 
is an a important topic........

Storting Data in tree
in heirachical manner 
eg. manageer->employee
its show a realtionship between nodes
each element in a tree is a represented as a node
top most node is a root node

Leaf node=>It refer to the node with no children 
Subtree=>a portion as a tree which can be viewed as a separate tree
children of node=>
Degree of node=>how many subtree a node have
Edge=>A link from the parent to a child  node is referred to as an edge
Siblings/Brothers=>
Internal node=>internal node is between a root node and  leaf node
level of node=>like level 0,level 1,level 3
Depth of a tree=>


Binary tree=>type of binaray=>1.strictly binary tree 2.Full binary tree 3.Complete binary tree
we always travel in tree left to right 

travering=>inorder,preorder,postorder

preorder:(root,left,right)
inorder:(left,root,right)
postorder:(left,right,root)
*/
import java.util.*;
class BinaryTreeProgram{
    
		class GetNode{
		
		GetNode left;
		int data;
		GetNode right;
		public GetNode(int key){
			left=null;
			data=key;
			right=null;
		} 		
	}
	GetNode root;
	public BinaryTreeProgram(){
		root=null;
	}
	
	public GetNode insert(GetNode root,int data){                                                                       
	    if(root==null){
		  root=new GetNode(data);  
		  return root;
	    }
		if(data<root.data){
			root.left=insert(root.left,data);
		}else{
			root.right=insert(root.right,data);
		}
		return root;
	}
	
	public void inorder(GetNode root){
	 if(root!=null){
		 inorder(root.left);
		 System.out.print(root.data+"->");
		 inorder(root.right);
	 }
	}
	
	public void preorder(GetNode root){
	if(root!=null){
		 System.out.print(root.data+"->");
		 preorder(root.left);
		 preorder(root.right);
	 }
	}
	public void postorder(GetNode root){
	 
	 	if(root!=null){
		 postorder(root.left);
		 postorder(root.right);
		 System.out.print(root.data+"->");
		}
	}
	
	
	
   public static void main(String args[]){
	   
	   
		Scanner sc=new Scanner(System.in);
		BinaryTreeProgram obj=new BinaryTreeProgram();
		System.out.println();
		while(true){
		System.out.println();
		System.out.println("1. insert/append");
		System.out.println("2. inorder");
		System.out.println("3. postorder");
		System.out.println("4. preorder");
		System.out.println("0 exit");
		System.out.println();
		
		int ch=sc.nextInt();
		
		switch(ch){
			 case 0:
			System.exit(0);
			 break;
			 case 1:
			 int arr[]={36,26,46,21,31,11,24,41,56,51,66};
             for(int i=0;i<arr.length;i++){			 
             obj.root=obj.insert(obj.root,arr[i]);		 
			 }
			 break;
			 case 2:
			 obj.inorder(obj.root);
			 break;
			 case 3:
			 obj.postorder(obj.root);
			 break;
			 case 4:
			 obj.preorder(obj.root);
			 break;
			 
		}
		}
		
		
	}

}