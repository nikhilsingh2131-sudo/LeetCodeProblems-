
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int bulb : bulbs) {
            map.put(bulb, map.getOrDefault(bulb, 0) + 1);
        }

        List<Integer> ans = new ArrayList<>();

        for(int key : map.keySet()) {
            if(map.get(key) % 2 == 1) {
                ans.add(key);
            }
        }

        Collections.sort(ans);

        return ans;
    }
}
