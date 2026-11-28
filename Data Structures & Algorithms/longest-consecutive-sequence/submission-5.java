class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hset = new HashSet<>();
        for(int i = 0;i < nums.length; i++){
            hset.add(nums[i]);
        }
        int res = 0;
        for(int i = 0; i < nums.length; i++){
            int ans = 0;
            if(hset.contains(nums[i])){
                int ele = nums[i];
                if(hset.contains(ele-1)){
                    continue;
                }
                ele = nums[i];
                while(hset.contains(ele++)){
                    ans++;
                }
            }
            res = Math.max(ans,res);
        }
        return (res == 0) ? 0 : res;
    }
}
