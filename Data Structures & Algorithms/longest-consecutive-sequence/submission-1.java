class Solution {
    public int longestConsecutive(int[] nums) {
        // Set<Integer> numSet = new HashSet<>();
        // for(int e: nums){
        //     numSet.add(e);
        // }

        // int max = 0;

        // for(int c : numSet){
        //     if(!numSet.contains(c - 1)){
        //         int current = c ;
        //         int length = 1;
            

        //         while(numSet.contains(current + 1)){
        //             current++;
        //             length++;
        //         }
        //         max = Math.max(max, length);
        //     }
            
        // }

        // return max;

















        // Second try
        Set<Integer> set = new HashSet<>();
        int result = 0;
        for(int n : nums){
            set.add(n);
        }

        for(int s : set){
            if(!set.contains(s-1)){
                List<Integer> consecutive = new ArrayList<>();
                consecutive.add(s);

                int next = s+1;
                while(set.contains(next)){
                    consecutive.add(next);
                    next += 1;
                }

                
                result = Math.max(result, consecutive.size());
            }
            

        }

        return result;
    }
}
