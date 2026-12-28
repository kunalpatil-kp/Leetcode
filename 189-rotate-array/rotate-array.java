class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = (n - (k % n)) % n;
        int [] temp = new int[k];
        for(int i=0;i<k;i++){
            temp[i] = nums[i];
        }
        for(int i=0;i<n-k;i++){
            nums[i] = nums[i + k];
        }
        for(int i=0;i<k;i++){
            nums[n - k + i] = temp[i];
        }



    }
}