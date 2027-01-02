class Solution {
    public int secondHighest(String s) {

        int max = -1;
        int second = -1;

        for(char ch : s.toCharArray()) {

            if(Character.isDigit(ch)) {

                int n = ch - '0';

                if(n > max) {
                    second = max;
                    max = n;
                }
                else if(n < max && n > second) {
                    second = n;
                }
            }
        }

        return second;
    }
}