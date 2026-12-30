class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list=new ArrayList<>();
        Arrays.sort(nums);
      
        for(int i=0;i<nums.length;i++){
            if(i>0 && nums[i]==nums[i-1])continue;
            // if(nums[i]>0) break;
             int k=nums.length-1, j=i+1;
            while(j<k){
                int target=0;
                int ans=nums[i]+nums[j]+nums[k];
                if(ans<target) j++;
                else if(ans>target) k--;
                else {
                    list.add(Arrays.asList(nums[i],nums[j],nums[k]));
                       j++;
                    k--;
                    while(j<k && nums[j]==nums[j-1]) j++;
            }
        }
        }
        return list;
    }
}
