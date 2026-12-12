class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm=new HashMap<>();
        for(String str:strs){
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String word=new String(chars);
            List<String> s=hm.containsKey(word)?hm.get(word):new ArrayList<>();
            s.add(str);
            hm.put(word,s);
        }
        return new ArrayList<>(hm.values());
    }
}