//if a person is above 18 then it is eligible for voting 

import java.util.*;

class EligiblityProgram{

public static boolean eligiblityProgram(int age){
   if(age>18){
    return true;
   }
   return false;
}

public static void main(String args[]){
		
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter a Age of Person...");
  int age=sc.nextInt();
 
  
 boolean isElgible=eligiblityProgram(age);
   if(isElgible){
   System.out.println("Person is Eligible for voting");
   }else{
   System.out.println("No Person is not Eligible for voting");
   }
}

}