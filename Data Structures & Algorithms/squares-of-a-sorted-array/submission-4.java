class Solution {
    public int[] sortedSquares(int[] nums) {
      int n = nums.length;
      int left = 0; 
      int right = n-1;
      int[] res = new int[n];
      int resIndex = n-1;
      while(left<=right){
        if(Math.abs(nums[left]) > Math.abs(nums[right])){
            res[resIndex] = nums[left] * nums[left];
            left++;
        } else{
            res[resIndex] = nums[right] * nums[right];
            right--;
        }
        resIndex--;
      }
      return res;
        
    }
}