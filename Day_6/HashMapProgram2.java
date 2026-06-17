//user input in hashDemo

import java.util.*;

class HashMapProgram2{
 
  public static void main(String args[]){
   
	HashMap<Integer,String> hash=new HashMap<Integer,String>();
	hash.put(101,"Dnyaneshwar");
	hash.put(102,"Mayur");
	hash.put(103,"Roshan");
	hash.put(104,"Dnyaneshwar");
	hash.put(105,"Mayur");
	hash.put(106,"Roshan");
	
	
	//acesss

		int key = 101; 
		System.out.println(key + " is used for this value " + hash.get(key));

  //remove
	 System.out.println(key + " is removed " + hash.remove(key));

	
	for(Map.Entry m: hash.entrySet()){
	 System.out.println(m.getKey()+ " "+m.getValue());
	}
	
  }

  
  
  }