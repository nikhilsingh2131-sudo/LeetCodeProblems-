
class Solution {
    public String baseNeg2(int N) {

        if (N == 0) {
            return "0";
        }

        String str = "";

        while (N != 0) {

            if (Math.abs(N % 2) == 1) {
                str += "1";
                N = (N - 1) / (-2);
            }
            else {
                str += "0";
                N = N / (-2);
            }
        }

        StringBuilder sb = new StringBuilder(str);
        sb.reverse();

        return sb.toString();
    }
}
