class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;

        for(int i=0 ; i<tokens.length; i++){
            try{
                int num = Integer.parseInt(tokens[i]);
                stack.push(num);
            }catch (NumberFormatException e){
                int b = stack.pop();
                int a = stack.pop();

                switch (tokens[i]){
                    case "+" : 
                    result = a + b;
                    break;
                    case "-" : 
                    result = a - b;
                    break;
                    case "*" : 
                    result = a * b;
                    break;
                    case "/" : 
                    if (b == 0) throw new ArithmeticException();
                    result = a / b;
                    break;
                }

                stack.push(result);
                
            }
            
        }

        return stack.pop();

    }
}
