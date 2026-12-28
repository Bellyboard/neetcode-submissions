class Solution {
    public boolean isPalindrome(String s) {
        String s1=s.replaceAll("\\s","").toLowerCase();
        String s2=s1.replaceAll("[^a-zA-Z0-9]","");
        System.out.print(s2);
        int l=0,r=s2.length()-1;
        while(l<r){
            if(s2.charAt(l)!=s2.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
}
