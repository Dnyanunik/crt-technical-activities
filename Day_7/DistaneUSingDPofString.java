//Given Strings s and t.return the minimum number of operations required to convert s to t.
import java.util.*;

public class DistaneUSingDPofString{
    
public static int editDistance(String s, String t) {
    int m = s.length();
    int n = t.length();

    int[][] dp = new int[m + 1][n + 1];

    for (int i = 0; i <= m; i++)
        dp[i][0] = i;

    for (int j = 0; j <= n; j++)
        dp[0][j] = j;

    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (s.charAt(i - 1) == t.charAt(j - 1)) {
                dp[i][j] = dp[i - 1][j - 1];
            } else {
                dp[i][j] = 1 + Math.min(r
                    dp[i - 1][j - 1],
                    Math.min(dp[i - 1][j], dp[i][j - 1])
                );
            }
        }
    }
	
    return dp[m][n];
}
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
  System.out.println("Enter a String first::");
  String s1=sc.nextLine();
   System.out.println("Enter a String second::");
  String s2=sc.nextLine();
  
  int result=editDistance(s1,s2);
  

  
  if(result==0){
    System.out.println("Both Strings are same");
     System.out.println("Minimum operation required::"+result);
  }else{
     System.out.println("Minimum operation required::"+result);   
  }
  }
  
}
