class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {

        List<List<Integer>> ans = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (j < s.length()) {

            while (j < s.length() && s.charAt(i) == s.charAt(j)) {
                j++;
            }

            if (j - i >= 3) {
                ans.add(Arrays.asList(i, j - 1));
            }

            i = j;
        }

        return ans;
    }
}