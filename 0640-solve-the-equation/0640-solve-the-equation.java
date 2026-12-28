
class Solution {

    public String solveEquation(String equation) {

        String[] arr = equation.split("=");

        int a = 0, b = 0;
        int c = 0, d = 0;

        String s = arr[0];

        int sign = 1;
        int i = 0;

        while (i < s.length()) {

            if (s.charAt(i) == '+') {
                sign = 1;
                i++;
            }
            else if (s.charAt(i) == '-') {
                sign = -1;
                i++;
            }

            int num = 0;
            boolean foundDigit = false;

            while (i < s.length() &&
                   Character.isDigit(s.charAt(i))) {

                num = num * 10 + (s.charAt(i) - '0');
                foundDigit = true;
                i++;
            }

            if (i < s.length() && s.charAt(i) == 'x') {

                if (!foundDigit) {
                    num = 1;
                }

                a += sign * num;
                i++;
            }
            else {
                b += sign * num;
            }
        }

        s = arr[1];

        sign = 1;
        i = 0;

        while (i < s.length()) {

            if (s.charAt(i) == '+') {
                sign = 1;
                i++;
            }
            else if (s.charAt(i) == '-') {
                sign = -1;
                i++;
            }

            int num = 0;
            boolean foundDigit = false;

            while (i < s.length() &&
                   Character.isDigit(s.charAt(i))) {

                num = num * 10 + (s.charAt(i) - '0');
                foundDigit = true;
                i++;
            }

            if (i < s.length() && s.charAt(i) == 'x') {

                if (!foundDigit) {
                    num = 1;
                }

                c += sign * num;
                i++;
            }
            else {
                d += sign * num;
            }
        }

        int x = a - c;
        int n = d - b;

        if (x == 0 && n == 0) {
            return "Infinite solutions";
        }

        if (x == 0) {
            return "No solution";
        }

        return "x=" + (n / x);
    }
}
