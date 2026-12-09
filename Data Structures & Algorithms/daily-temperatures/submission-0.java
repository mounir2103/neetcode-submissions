class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] result = new int[temperatures.length];

        for (int i=0; i<temperatures.length; i++){

            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                int previous = stack.pop();
                int duration = i - previous;
                result[previous] = duration;
            }

            stack.push(i);
        }
        return result;
            
        
    }
}
