class Solution {
    private int m;
    private int[] nums;
    private boolean[] set;

    public int arrayNesting(int[] nums) {
        this.m = nums.length;
        this.nums = nums; this.set = new boolean[m];
        int mx = 0;

        for (int i = 0; i < m; i++) {
            if (set[i]) continue;

            int d = comp(i);

            if (d > mx) mx = d;
        }

        return mx;
    } 

    public int comp(int src) {
        int prev = nums[src];

        set[prev] = true;

        int q = 1;
        while (q < m) {
            int next = nums[prev];

            if (!set[next]) {
                set[next] = true; q++; prev = next;
            } else return q;
        } 

        return q;
    }
}