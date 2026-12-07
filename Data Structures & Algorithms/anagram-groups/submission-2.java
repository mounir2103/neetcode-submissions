class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // HashMap<String, List<String>> map = new HashMap<>();
        // List<List<String>> result = new ArrayList<>();

        // for(int i=0; i<strs.length; i++){
        //     char[] chars = strs[i].toCharArray();
        //     Arrays.sort(chars);
        //     String sorted = new String(chars);

        //     map.computeIfAbsent(sorted, k -> new ArrayList<>()).add(strs[i]);
        // }

        // for(String k: map.keySet()){
        //     result.add(map.get(k));
        // }

        // return result;

















        // Second try
        // HashMap<String, List<String>> map = new HashMap<>();
        // List<List<String>> result = new ArrayList<>();

        // for(String s : strs){
        //     char[] chars = s.toCharArray();
        //     Arrays.sort(chars);
        //     String sorted = new String(chars);
        //     map.computeIfAbsent(sorted, k -> new ArrayList<String>()).add(s);
        // }

        // for(String str : map.keySet()){
        //     result.add(map.get(str));
        // }

        // return result;















        HashMap<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            map.computeIfAbsent(sorted, k -> new ArrayList<String>()).add(s);
        }

        List<List<String>> result = new ArrayList<>();
        for(String s : map.keySet()){
            result.add(map.get(s));
        }

        return result;


    }
}
