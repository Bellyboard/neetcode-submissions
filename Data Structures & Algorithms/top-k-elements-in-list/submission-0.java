class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] count=new List[nums.length+1]; // all the values are null for now, need to initalise this
        for(int i=0;i<count.length;i++){
            count[i]=new ArrayList<>();
        }
        Map<Integer,Integer> map=new HashMap<>();
        for(int n:nums){
            map.put(n, map.getOrDefault(n,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            count[entry.getValue()].add(entry.getKey());
        }
        int ans[]=new int[k];
        int idx=0;
        for(int i=count.length-1;i>0 && idx<k;i--){
            for(int n:count[i]){
                ans[idx++]=n;
                if(idx==k){
                    return ans;
                }
            }

        }

return ans;
    }
}
