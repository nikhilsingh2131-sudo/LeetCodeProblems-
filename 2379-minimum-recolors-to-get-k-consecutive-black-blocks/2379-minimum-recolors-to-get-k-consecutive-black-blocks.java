class Solution {
    public int minimumRecolors(String blocks, int k) {

        int i = 0;
        int j = 0;

        int count = 0;
        int ans = Integer.MAX_VALUE;

        while (j < blocks.length()) {

            // 1. Calculation
            if (blocks.charAt(j) == 'W') {
                count++;
            }

            // 2. Window size check
            if (j - i + 1 < k) {
                j++;
            }

            else if (j - i + 1 == k) {

                // 3. Answer calculation
                ans = Math.min(ans, count);

                // 4. Remove calculation
                if (blocks.charAt(i) == 'W') {
                    count--;
                }

                // 5. Slide window
                i++;
                j++;
            }
        }

        return ans;
    }
}