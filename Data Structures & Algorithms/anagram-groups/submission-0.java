class Solution {
    public static List<Integer> createAnagramArray(String str){
        int[] alphabet = new int[26];
        for(int i = 0;i<str.length();i++){
            alphabet[str.charAt(i) - 'a']++;
        }
        List<Integer> list = new ArrayList<>();
        for(int i = 0;i<alphabet.length;i++){
            list.add(alphabet[i]);
        }
        return list;
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        HashMap<List<Integer>,List<String>> map = new HashMap<>();
        for(int i = 0;i<strs.length;i++){
            List<Integer> checked = Solution.createAnagramArray(strs[i]);
            if(!map.containsKey(checked)){
                map.put(checked,new ArrayList<>(List.of(strs[i])));
            }
            else if(map.containsKey(checked)){
                map.get(checked).add(strs[i]);
            }
        }
        for (List<String> value : map.values()) {
            result.add(value);
        }
        return result;
    }
}
