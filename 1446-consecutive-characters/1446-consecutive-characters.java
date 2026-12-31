class Solution {
    public int maxPower(String s) {

        int max =0;

        for(int i =0; i<s.length() ; i++){
            int j = i+1;
            int freq = 1;

            while(j < s.length() && s.charAt(i)==s.charAt(j)){
                freq++;
                j++;
            }

            max = Math.max(freq , max);
        }

        return max;
    }
}