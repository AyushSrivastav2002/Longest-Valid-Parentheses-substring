public class Solution {
  public int Validparentheses(String s){

    //Edge case check.
    if(s==null || s.length()==0){
      return 0;
    }
    int maxLength=0;

    //Stack to store indices of characters.
    java.util.Stack<Integer> stack = new java.util.Stack<>();
    
    //Base index to help calculate length from the start.
    stack.push(-1);

    for (int i=0; i<s.length();i++){
      char c = s.charAt(i);

      if (c == '('){

        //store the index of '('
        stack.push(i);

      } else{

        // For ')', pop the last index
        stack.pop();

        if (stack.isEmpty()){

        //Reset boundary if stack becomes empty
          stack.push(i);

        } else {

          // Valid length = current index-last unmatched index
          int Length = i - stack.peek();
          maxLength = Math.max(maxLength, Length);
        }
      }
    }
    return maxLength;
  }
}
