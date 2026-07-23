import java.util.Scanner;
public class Main {
  public static void main(String[]args){
  Scanner input = new Scanner(System.in);
  Solution sol = new Solution();

  System.out.println("====================================");
  System.out.println("  Longest Valid Parentheses Calculator"  );
  System.out.println("====================================");
  System.out.println("Enter a string containing '(' and ')':");

  //Read string input from the user.
  String str = input.nextLine();

  //Calculate the result.
  int result = sol.Validparentheses(str);
  
  //Display the output
  System.out.println("Length of longest valid substring:" +result);

   input.close();

  }
}
