//recursion using factorial

public class FactUsingRecursion{
     public int fact(int n){
         if(n==0||n==1){
             return 1;
         }
         return n*fact(n-1);
     }
    public static void main(String args[]){
        Main m=new Main();
      int result=m.fact(5);
      
      System.out.println("Factorail of 5 is "+result);
}
}