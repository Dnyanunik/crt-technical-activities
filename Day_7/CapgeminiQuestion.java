import java.util.*;


class CapgeminiQuestion{
	
	
public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter no of semester");
	int semsize=sc.nextInt();
	
	int Noofsubjects[]=new int[semsize];
	int maxMarks[]=new int[semsize];
	for(int i=0;i<semsize;i++){
		System.out.println("Enter no of subjects in "+(i+1)+"semester:");
		Noofsubjects[i]=sc.nextInt();
	}
	
	for(int i=0;i<semsize;i++){
	  int value=Noofsubjects[i];
	   int temp[]=new int[value];
	  System.out.println("Marks obtained in Semester :"+(i+1));
	  //input......
	  for(int j=0;j<value;j++){
		 temp[j]=sc.nextInt();
	  }
	  
	  int max=temp[0];
	  for(int k=0;k<temp.length;k++){
		  if(temp[k]>max){
			  max=temp[k];
		  }
	  }
	    //adding max elements in array.
		  maxMarks[i]=max; 
	  
	}
	
	for(int i=0;i<maxMarks.length;i++){
		System.out.println("Maximum mark in "+(i+1)+"semester "+maxMarks[i]);
	}
	
	
}
}