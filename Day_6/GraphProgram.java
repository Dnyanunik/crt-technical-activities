//Graph DataStructure..
/*
Graph is DataStructure is a collection of vertices and edges.....
Types of Graph=> 1)directed Graph 2)indirected Graph
Cycle=>
Cyclic Graph=>Contain one cycle
Acyclic Graph=>no cycle
Indegree:
Outdegree:
complete Graph
connected graph and unconnected graph
Tree=>Tree is a connected acyclic graph

undirected and unweighted graph..
directed and unweighted graph...

nodes[a b c d e]
*/

import java.util.*;
class GraphProgram{
  int nodeCount;
  ArrayList<String> nodes;
  ArrayList<ArrayList<Integer>> graph;    
  public GraphProgram(){
   nodeCount=0;
   nodes=new ArrayList<>();
   graph=new ArrayList<>();
  }
  
  public void addNode(String v){
    if(nodes.contains(v)){
	System.out.println(v+"is already present");
	}else{
	++nodeCount;
	nodes.add(v);
	ArrayList<Integer> temp=new ArrayList<>();
	for(int i=0;i<nodeCount;i++){
		temp.add(0);	
	}
	graph.add(temp);
	for(ArrayList<Integer> row : graph){
    while(row.size() < nodeCount){
        row.add(0);
    }
	}
	}
  }
  
  public void addEdge(String v1,String v2){
	  

	  if(!nodes.contains(v1)){
		  System.out.println(v1+" is not present");
	  }else if(!nodes.contains(v2)){
		  System.out.println(v2+" is not present");
	  }else {
		  int index1=nodes.indexOf(v1);
		  int index2=nodes.indexOf(v2);
		  
		 graph.get(index1).set(index2,1);
		 graph.get(index2).set(index1,1);
	  }
	  
	  System.out.println(v1+"->"+v2+"edge add successfully..");
  }
  
    public void addEdgeWithWeight(String v1,String v2,int weight){
	  

	  if(!nodes.contains(v1)){
		  System.out.println(v1+" is not present");
	  }else if(!nodes.contains(v2)){
		  System.out.println(v2+" is not present");
	  }else {
		  int index1=nodes.indexOf(v1);
		  int index2=nodes.indexOf(v2);
		  
		 graph.get(index1).set(index2,weight);
		 graph.get(index2).set(index1,weight);
	  }
	  
	  System.out.println(v1+"->"+v2+"edge add successfully.. with weight"+weight);
  }
  
  public void edgedirectedweighted(String v1,String v2,int weight){
	  

	  if(!nodes.contains(v1)){
		  System.out.println(v1+" is not present");
	  }else if(!nodes.contains(v2)){
		  System.out.println(v2+" is not present");
	  }else {
		  int index1=nodes.indexOf(v1);
		  int index2=nodes.indexOf(v2);
		  
		 graph.get(index1).set(index2,weight);
	  }
	  
	  System.out.println(v1+"->"+v2+"edge directed add successfully.. with weight"+weight);
  }
  
  public void PrintGraph(){
   for(int i=0;i<nodeCount;i++){
    for(int j=0;j<nodeCount;j++){
	  System.out.print(graph.get(i).get(j)+" ");
	}
	System.out.println();
   }
  }
  
  public void deleteNode(String v){
	  if(!nodes.contains(v)){
		  System.out.println(v+" is not present in Array list");
	  }else{
	  int index=nodes.indexOf(v);
	  
	  nodes.remove(index);
	  graph.remove(index);
	  
	  for(ArrayList<Integer>row: graph){
		  row.remove(index);
	  }
	  nodeCount--;
  }
 }
  
  public static void  main(String args[]){
  Scanner sc=new Scanner(System.in);
   
   
   GraphProgram obj=new GraphProgram();
  while(true){
  System.out.println("1. (insertion) add a node adjacency matrix representation");
   System.out.println("2 (insertion) add a edge adjacency matrix representation");
 System.out.println("3. (insertion) add a edge undirected weighted graph");
 System.out.println("4. (insertion) add a edge directed weighted graph");
 System.out.println("5. print Graph");
 System.out.println("6. Delete Operation");
 System.out.println("0 for exit");

 System.out.println("Enter a choice::");
  int ch=sc.nextInt();
  sc.nextLine();
   if(ch==1){
     System.out.println("Enter a vertex::");
	 String v=sc.nextLine();
	 obj.addNode(v);
   }else if(ch==2){
    System.out.println(obj.nodes);
	System.out.print("Enter a vertex v1: ");
	String v1=sc.nextLine();
	System.out.print("Enter a vertex v2: ");
	String v2=sc.nextLine();
	obj.addEdge(v1,v2);
	
	}else if(ch==3){
		System.out.println(obj.nodes);
		System.out.print("Enter a vertex v1: ");
		String v1=sc.nextLine();
		System.out.print("Enter a vertex v2: ");
		String v2=sc.nextLine();
		System.out.println("Enter a weight do you want to add here..");
		int weight=sc.nextInt();
		obj.addEdgeWithWeight(v1,v2,weight);
	}else if(ch==4){
	 System.out.println(obj.nodes);
		System.out.print("Enter a vertex v1: ");
		String v1=sc.nextLine();
		System.out.print("Enter a vertex v2: ");
		String v2=sc.nextLine();
		System.out.println("Enter a weight do you want to add here..");
		int weight=sc.nextInt();
		obj.edgedirectedweighted(v1,v2,weight);
	}else if(ch==5){
	obj.PrintGraph();
	
	}else if(ch==6){
		System.out.println(obj.nodes);
		System.out.println("Enter a node do you want to delete..");
		String v1=sc.nextLine();
	obj.deleteNode(v1);
	}else if(ch==0){
	System.exit(1);
	}else{
	 System.out.println("please entera valid choice..");
	}
  }
  
  }


}