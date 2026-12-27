class Solution {
    public boolean isPalindrome(String res) {
        String ts = res.replaceAll("\\s+", "").toLowerCase();
        String s=ts.replaceAll("[^a-zA-Z0-9]","");
        // System.out.print(result);
        int i=0,j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            // while(i<j && !alphaNum(s.charAt(i))){i++;}
            // while(i<j && !alphaNum(s.charAt(j))){j--;}
            i++;
            j--;
        }
        return true;
    }
}
