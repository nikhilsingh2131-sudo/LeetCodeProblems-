import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        Map<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        List<Integer> list = new ArrayList<>(map.values());

        Collections.sort(list);

        int delete = 0;

        for(int i = 0; i < list.size() - k; i++) {
            delete += list.get(i);
        }

        return delete;
    }
}