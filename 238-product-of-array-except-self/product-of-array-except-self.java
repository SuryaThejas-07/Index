class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] sol = new int[nums.length];

        int mul = 1;

        // Prefix pass
        for (int i = 0; i < nums.length; i++) {
            sol[i] = mul;
            mul = mul * nums[i];
        }

        int mul1 = 1;

        // Suffix pass
        for (int i = nums.length - 1; i >= 0; i--) {
            sol[i] = sol[i] * mul1;
            mul1 = mul1 * nums[i];
        }

        return sol;
    }
}