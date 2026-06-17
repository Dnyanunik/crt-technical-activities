/* IMPORTANT: Multiple classes and nested static classes are supported */

/*
 * uncomment this if you want to read input.
//imports for BufferedReader
import java.io.BufferedReader;
import java.io.InputStreamReader;

//import for Scanner and other utility classes
import java.util.*;
*/

// Warning: Printing unwanted or ill-formatted data to output will cause the test cases to fail

import java.util.*;
class TestClass {

    public static void uploadPhoto(int L,int N,int W[],int H[]){
       for(int i=0;i<W.length;i++){
         if(W[i]<L||H[i]<L){
            System.out.println("UPLOAD ANOTHER");
         }else{
            int s=W[i]*W[i];
            if(s==W[i]*H[i]){
                System.out.println("ACCEPTED");
            }else{
                System.out.println("CROP IT");
            }
         }
       }
    }
    public static void main(String args[] ) throws Exception {
        /* Sample code to perform I/O:
         * Use either of these methods for input

        //BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String name = br.readLine();                // Reading input from STDIN
        System.out.println("Hi, " + name + ".");    // Writing output to STDOUT

        //Scanner
        Scanner s = new Scanner(System.in);
        String name = s.nextLine();                 // Reading input from STDIN
        System.out.println("Hi, " + name + ".");    // Writing output to STDOUT

        */

        // Write your code here
        Scanner sc=new Scanner(System.in);
       int L=sc.nextInt();
       sc.nextLine();
       int N=sc.nextInt();
       sc.nextLine();
       int W[]=new int[N];
       int H[]=new int[N];
       for(int i=0;i<N;i++){
         W[i]=sc.nextInt();
         H[i]=sc.nextInt();
       }
     
       uploadPhoto(L,N,W,H);

    }
}
