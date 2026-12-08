class Solution {
    public int maxArea(int[] heights) {

        // int left  = 0;
        // int right = heights.length -1;

        // int max = 0;
        // int area =0;
        // while(left < right){
        //     area = (right - left) * (Math.min(heights[right], heights[left]));
        //     max = Math.max(max, area);
        //     if(heights[left] < heights[right]){
        //         left++;
        //     }else {
        //         right--;
        //     }
        // }

        // return max;



















        // Second try
        int max = 0;
        int size = heights.length;

        int left = 0;
        int right = size - 1;

        while(left < right){
            int area = Math.min(heights[left], heights[right]) * (right - left);
            max = Math.max(max, area);

            if(heights[left] < heights[right]){
                left++;
            }else{
                right--;
            }

        }

        return max;

    }
}
