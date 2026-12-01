class NumArray {
    int pf[];

    public NumArray(int[] nums) {
        pf = new int[nums.length + 1];
        this.pf[0] = 0;
        for (int i = 0; i < nums.length; i++) {
            pf[i + 1] = pf[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return pf[right + 1] - pf[left];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */