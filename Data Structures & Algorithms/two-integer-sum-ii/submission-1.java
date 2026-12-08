class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // int left = 0;
        // int right = numbers.length - 1;
        // int sum = 0;

        // int [] result = new int[2];

        // while(left < right){
        //     sum = numbers[left] + numbers[right]; 
        //     if(sum < target){
        //         left++;
        //     }else if(sum > target){
        //         right--;
        //     }else{
        //         result[0] = left+1;
        //         result[1] = right+1;
        //         break;
        //     }
        // }
        

        // return result;
















        // Second try
        int left = 0;
        int right = numbers.length - 1;
        int sum = 0;

        int[] result = new int[2];

        while(left < right){
            sum = numbers[left] + numbers[right]; 
            if(sum < target){
                left++;
            }
            else if(sum > target){
                right--;
            }
            else{
                result[0] = left+1;
                result[1] = right+1;
                break;
            }

        }

        return result;
        
    }
}
