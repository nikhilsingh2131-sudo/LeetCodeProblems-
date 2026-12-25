class Solution {
    public int countCharacters(String[] words, String chars) {

       int count =0;

       int[] freq = new int[26];

       for(char ch : chars.toCharArray()){
        freq[ch - 'a']++;
       } 

       for(int i =0 ; i<words.length ; i++){
         String word = words[i];

         if(possible(word , freq)){
            count += word.length();
         }
       } 

       return count;
        
    }private boolean possible(String word , int[]freq){

       int[] temp = freq.clone();

        for (char ch : word.toCharArray()) {

            if (temp[ch - 'a'] < 1) {
                return false;
            }

            temp[ch - 'a']--;
        }

        return true;
    }
}