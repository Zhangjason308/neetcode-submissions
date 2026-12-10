class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> sortedAnagrams = new HashMap<>();

        for (String s: strs){
            char[] strArr = s.toCharArray();
            Arrays.sort(strArr);
            String sortedStr = new String(strArr);

            sortedAnagrams.putIfAbsent(sortedStr, new ArrayList<>());
            sortedAnagrams.get(sortedStr).add(s);
        }

        return new ArrayList<>(sortedAnagrams.values());    
    }
}
