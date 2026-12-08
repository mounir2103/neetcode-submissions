class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        // HashMap<Integer, Integer> map = new HashMap<>();
        // int[] result = new int[k];

        // for(int i=0; i<nums.length; i++){
        //     map.merge(nums[i], 1, Integer :: sum);
        // }

        // List<Map.Entry<Integer, Integer>> sortedValues = new ArrayList<>(map.entrySet());
        // sortedValues.sort(Map.Entry.comparingByValue(Collections.reverseOrder()));

        // for(int j=0; j<k; j++){
        //     result[j] = sortedValues.get(j).getKey();
        // }
        // return result;


        // Second try
        // HashMap<Integer, Integer> map = new HashMap<>();
        // int[] result = new int[k];

        // for(int i=0; i<nums.length; i++){
        //     map.merge(nums[i], 1, Integer :: sum);
        // }

        // List<Map.Entry<Integer, Integer>> sorted = new ArrayList<>(map.entrySet());
        // sorted.sort(Map.Entry.comparingByValue(Collections.reverseOrder()));


        // for(int i=0; i<k; i++){
        //     result[i] = sorted.get(i).getKey();
        // }


        // return result;


















        // Third try
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] result = new int[k];
        for(int n : nums){
            map.merge(n, 1, Integer :: sum);
        }

        List<Map.Entry<Integer, Integer>> sorted = new ArrayList<>(map.entrySet());
        sorted.sort(Map.Entry.comparingByValue(Collections.reverseOrder()));

        for(int i=0; i<k; i++){
            result[i] = sorted.get(i).getKey();
        }

        return result;


    }
}
