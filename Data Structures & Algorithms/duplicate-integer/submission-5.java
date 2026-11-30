class Solution {
    public boolean hasDuplicate(int[] nums) {
        // Set<Integer> seen = new HashSet<>();
        // for(int n : nums){
        //     if(!seen.add(n)){
        //         return true;
        //     }
            
        // }
        // return false;


        Set<Integer> set = new HashSet<>();
        boolean result = false;

        for(int n : nums){
            if(!set.add(n)){
                result = true;
            }
        }

        return result;
    }
}