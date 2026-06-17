import java.util.*;

public class SecurityKey{
  
  public static int createKey(String data){
	  
	int count=0;  
	boolean flag=false;
    int len=data.length();	  
   for(int i=0;i<len;i++){
    for(int j=i+1;j<len;j++){
		if(data.charAt(i)==data.charAt(j)){
			 count++;
			 flag=true;
		}
	}
  }
  if(flag==false){
		return -1;
	}
	return count;
   }
  
public static void main(String args[]){

  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter a number(or data)");
  int num=sc.nextInt();
  //Now we take a input from a user...
   String data=Integer.toString(num);
   
    int key=createKey(data);
	if(key==-1){
		System.out.println("There is no replitated data..");
	}else{
		System.out.println("Security key is"+key);
	}

}





}