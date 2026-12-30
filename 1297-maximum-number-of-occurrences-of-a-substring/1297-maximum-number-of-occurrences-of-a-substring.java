
class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {

        int[] freq = new int[26];

        Map<String, Integer> map = new HashMap<>();

        int left = 0;
        int unique = 0;
        int ans = 0;

        for (int right = 0; right < s.length(); right++) {

            int index = s.charAt(right) - 'a';

            if (freq[index] == 0) {
                unique++;
            }

            freq[index]++;

            while (right - left + 1 > minSize) {

                int leftIndex = s.charAt(left) - 'a';

                freq[leftIndex]--;

                if (freq[leftIndex] == 0) {
                    unique--;
                }

                left++;
            }

            if (right - left + 1 == minSize && unique <= maxLetters) {

                String sub = s.substring(left, right + 1);

                map.put(sub, map.getOrDefault(sub, 0) + 1);

                ans = Math.max(ans, map.get(sub));
            }
        }

        return ans;
    }
}
