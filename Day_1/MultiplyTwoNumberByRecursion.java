//Multiply two number by recursion

public class MultiplyTwoNumberByRecursion{
     public int Twonumber(int x,int y){
         if(y==0){
             return 0;
         }
         return x + Twonumber(x, y - 1);
     }
    public static void main(String args[]){
        Main m=new Main();
      int result=m.Twonumber(5,5);
      
      System.out.println("Mutlipcaton of two number  is "+result);
}
}