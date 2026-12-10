class Solution {
    public int lengthOfLongestSubstring(String s) {
        // int left = 0;
        // int right = 0;
        

        // Set<Character> result = new HashSet<>();
        // int maxLength = 0;
        

        // while(right < s.length()){
        //     if(!result.add(s.charAt(right))){
                
        //         // left = right;
        //         // result = new HashSet<>();
        //         // result.add(s.charAt(left));

        //         result.remove(s.charAt(left));
        //         left++;
        //     }else{
        //         maxLength = Math.max(maxLength, result.size());
        //         right++;
        //     }
            
        // }

        // return maxLength;

















        // Second try
        // int max = 0;
        // Set<Character> set = new HashSet<>();

        // int left = 0;
        // int right = 0;
        // int size = s.length();

        // while(right < size){
        //     if(!set.add(s.charAt(right))){
                
        //         set.remove(s.charAt(left));
        //         left++; 
        //     }
        //     else{
        //         max = Math.max(max, set.size());
        //         right++;
        //     }
        // }


        // return max;

















        // third try
        int left = 0;
        int right = 0;

        int max = 0;

        Set<Character> set = new HashSet<>();

        while(right < s.length()){
            if(!set.add(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            }
            else{
                max = Math.max(max, set.size());
                right++;
            }
        }

        return max;
    }
}
