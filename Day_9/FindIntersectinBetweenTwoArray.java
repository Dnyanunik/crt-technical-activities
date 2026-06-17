//intersection of two array..
import java.util.*;

public class FindIntersectinBetweenTwoArray{
public static void main(String args[]){
 HashSet<Integer> arr1=new HashSet<>();
 HashSet<Integer> arr2=new HashSet<>();
 HashSet<Integer> result=new HashSet<>();
 
 arr1.add(1);
 arr1.add(2);
 arr1.add(2);
 arr1.add(1);
 
 arr2.add(2);
 arr2.add(2);

//declaration of logic is ok now for logic part we want check element in from 
//command element in second array

for(Integer i:arr2){
  if(arr1.contains(i)){
     result.add(i);
  }
}

System.out.println(result); 
 





}
}