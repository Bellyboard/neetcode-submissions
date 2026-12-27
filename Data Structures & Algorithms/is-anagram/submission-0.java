class Solution {
    public boolean isAnagram(String s, String t) {
char []ar= s.toCharArray();
char []br=t.toCharArray();
Arrays.sort(ar);
Arrays.sort(br);
return Arrays.equals(ar,br);
    }
}
