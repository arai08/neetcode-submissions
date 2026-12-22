class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n = nums.length;
        int[] prd = new int[n];

        for(int i=0; i<n; i++) {
            prd[i] = 1;
            for(int j=0; j<n; j++) {
                if(i != j) {
                    prd[i] *= nums[j];
                }
            }
        }

        return prd;
    }
}  
