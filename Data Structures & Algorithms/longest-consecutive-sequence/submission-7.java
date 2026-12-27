class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>set=new HashSet<>();
        if(nums.length==0) return 0;
        for(int i:nums){
            set.add(i);
        }
        int max=0;
        
        for(int num:set){
            if(!set.contains(num-1)){
                int cnt=1;
            while(set.contains(num+cnt)){
                cnt++;
            }
                max=Math.max(cnt,max);            
        }
        }
        return max;
    }
}
