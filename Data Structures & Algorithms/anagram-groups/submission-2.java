class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        for(String s : strs){
            char ch[]=s.toCharArray();
            Arrays.sort(ch);
            String ans=new String(ch);
            map.putIfAbsent(ans,new ArrayList<>());
            map.get(ans).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
