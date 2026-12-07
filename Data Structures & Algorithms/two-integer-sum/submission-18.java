class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        // HashMap<Integer, Integer> map = new HashMap<>();

        // for(int i=0; i<nums.length; i++){
        //     int compliment = target - nums[i];
        //     if(map.containsKey(compliment)){
        //         return new int[]{map.get(compliment), i};
        //     }

        //     map.put(nums[i], i);
        // }

        // return new int[]{-1, -1};



        // second try (HashMap approach)

        // HashMap<Integer, Integer> map = new HashMap<>();

        // for(int i=0; i<nums.length; i++){
        //     int compliment = target - nums[i];

        //     if(map.containsKey(compliment)){
        //         return new int[] {map.get(compliment), i};
        //     }

        //     map.put(nums[i], i);
        // }

        // return new int[] {-1, -1};
















        // Third try
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            int complement = target - nums[i];
            if(map.containsKey(complement)){
                return new int[] {map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[] {-1, -1};

        

        
    }
}
