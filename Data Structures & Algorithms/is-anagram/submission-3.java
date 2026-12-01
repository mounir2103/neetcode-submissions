class Solution {
    public boolean isAnagram(String s, String t) {
        // if(s.length() != t.length()){
        //     return false;
        // }
        // int[] count = new int[26];
        // for(int i=0 ; i<s.length() ; i++){
        //     count[s.charAt(i) - 'a']++;
        //     count[t.charAt(i) - 'a']--;
        // }
        // boolean result = true;
        // for(int j=0 ; j<26 ; j++){
        //     if(count[j] != 0){
        //         result = false;
        //     }
        // }
        // return result;
        
        //Second try

        // if(s.length() != t.length()){
        //     return false;
        // }

        // int[] count = new int[26];
        // for(int i=0; i<s.length(); i++){
        //     count[s.charAt(i) - 'a']++;
        //     count[t.charAt(i) - 'a']--;
        // }

        // for(int j=0; j<26; j++){
        //     if(count[j] != 0){
        //         return false;
        //     }
        // }

        // return true;

        //Third try

        int[] count = new int[26];
        
        if(s.length() != t.length()){
            return false;
        }


        for(int i=0; i<s.length(); i++){
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for(int n : count){
            if(n != 0){
                return false;

            }
        }

        return true;

    }
}