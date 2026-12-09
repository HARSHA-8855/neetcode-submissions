class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        for(int L = 0; L<nums.length; L++){
            for(int R = L+1; R< nums.length; R++){
                if(nums[L]==nums[R] && Math.abs(L-R) <= k){
                    return true;
                }
            }
        }
        return false;
        
    }
}