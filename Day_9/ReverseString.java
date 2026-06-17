//Reverse a String
import java.util.*;

class ReverseString{
public static void  main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter a String");
  String s=sc.nextLine();
  StringBuffer str=new StringBuffer(s);
  
  //reverse String
  for(int i=0;i<str.length();i++){
	  if(i>str.length()-i-1){
		  break;
	  }
	  if(i==str.length()-i-1){
	      continue;
	  }else{
	char frontchar=str.charAt(i);
	char backchar=str.charAt(str.length()-i-1);
	str.setCharAt(i,backchar);
	str.setCharAt(str.length()-i-1,frontchar);
	}
  }

 System.out.println(str);  
  
  
}

}