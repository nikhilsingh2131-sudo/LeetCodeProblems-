class Solution {
  public int maxEnvelopes(int[][] envelopes) {
    // Width ascending; for equal widths, height descending (sorts the caller's array in place)
    Arrays.sort(envelopes, (a, b) -> {
      if (a[0] == b[0]) {
        return Integer.compare(b[1], a[1]);
      }
      return Integer.compare(a[0], b[0]);
    });

    // tails[k]: smallest tail height of an increasing subsequence of length k + 1
    int[] dp = new int[envelopes.length];

    // Length of the longest increasing subsequence so far
    int length = 0;

    for (int[] envelope : envelopes) {
      int height = envelope[1];

      // Match returns its index; otherwise -(insertionPoint) - 1
      int index = Arrays.binarySearch(dp, 0, length, height);

      // Convert to the insertion point: first tail greater than height
      if (index < 0) {
        index = -(index + 1);
      }

      dp[index] = height;

      // Height is larger than every tail, so the subsequence grows
      if (index == length) {
        length++;
      }
    }

    return length;
  }
}