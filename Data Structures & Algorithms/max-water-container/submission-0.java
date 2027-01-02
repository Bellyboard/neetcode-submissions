class Solution {
    public int maxArea(int[] heights) {
        // Arrays.sort(heights);
        int l=0, r=heights.length-1;
        int min=heights[0],max=-1;
        while(l<r){
            int ans=Math.min(heights[l],heights[r]);
            max=Math.max(max,((r-l)*ans));
            if(heights[l]<heights[r]) l++;
            else r--;
        }
        return max;
    }
}
