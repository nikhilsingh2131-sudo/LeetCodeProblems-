
import java.util.*;

class Solution {
    public List<String> commonChars(String[] words) {

        List<String> ans = new ArrayList<>();

        String first = words[0];

        for (int i = 0; i < first.length(); i++) {

            char ch = first.charAt(i);

            boolean add = true;

            for (int j = 1; j < words.length; j++) {

                if (words[j].contains(String.valueOf(ch))) {
                    // character found
                } else {
                    add = false;
                    break;
                }
            }

            if (add) {
                ans.add(String.valueOf(ch));

                // Har word se ek occurrence remove karo
                for (int j = 1; j < words.length; j++) {
                    words[j] = words[j].replaceFirst(String.valueOf(ch), "");
                }
            }
        }

        return ans;
    }
}
