//Map
/*
Interface: When we have multiple solution to solve the problem
 loosing coupling and It Tight coupling....
 
 It is used to achieve a multiple inheritance
 
 Map=>key-value pair..
  Map is considered as a collection of entry objects
  
  Map.entry interface in java provides ceratain methods to access the maps
  
  HaspMap=>by defualt capacity is 16
  
  where a hashvalue is store--->
   index= hashcode % size;
   
   Linkhashmap data is comes in order data
   
*/

import java.util.*;

class HashMapProgram{
 
  public static void main(String args[]){
   
	LinkHashMap<Integer,String> hash=new LinkHashMap<Integer,String>();
	hash.put(101,"Dnyaneshwar");
	hash.put(102,"Mayur");
	hash.put(103,"Roshan");
	hash.put(104,"Dnyaneshwar");
	hash.put(105,"Mayur");
	hash.put(106,"Roshan");
	
	for(Map.Entry m: hash.entrySet()){
	 System.out.println(m.getKey()+ " "+m.getValue());
	}
	
  }

  
  
  }
