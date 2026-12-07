class Solution {
    public int[] productExceptSelf(int[] nums) {

        int prod = 1;
        int c = 0;

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0) {
                c++;
            }
            else {
                prod *= nums[i];
            }
        }

        for(int i = 0; i < nums.length; i++) {

            if(c > 1) {
                nums[i] = 0;
            }
            else if(c == 1) {
                if(nums[i] == 0) {
                    nums[i] = prod;
                }
                else {
                    nums[i] = 0;
                }
            }
            else {
                nums[i] = prod / nums[i];
            }
        }

        return nums;
    }
}