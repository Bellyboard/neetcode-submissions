class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        List<Integer> count[]=new List[nums.length+1];
        for(int i=0;i<count.length;i++){
            count[i]=new ArrayList<>();
        }
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
count[entry.getValue()].add(entry.getKey());
        }
int idx=0;
int ans[]=new int[k];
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
