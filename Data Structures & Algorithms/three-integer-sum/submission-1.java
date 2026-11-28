class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        HashSet<String> hset = new HashSet<>();
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left = i + 1,right = nums.length - 1;
            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];
                if(sum == 0){
                    List<Integer> a = new ArrayList<>();
                    String str = String.valueOf(nums[i]) + "#" + String.valueOf(nums[left]) + "#" + String.valueOf(nums[right]); 
                    if(hset.contains(str)){
                        continue;
                    }else{
                    a.add(nums[i]);
                    a.add(nums[left]);
                    a.add(nums[right]);
                    ans.add(new ArrayList<>(a));
                    hset.add(str);
                    left++;
                    right--;
                     while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    }
                }else if(sum > 0){
                    right--;
                }else{
                    left++;
                }
            }
        }
        return ans;
    }
}
