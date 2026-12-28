class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer>ans = new ArrayList<>();

        int n= s.length();

        int[]last = new int[26];

        for(int i =0 ; i< s.length() ;i++){
            last[s.charAt(i) - 'a'] = i;
        }

        int start =0;
        int end =0;

        for(int i=0;i<s.length() ; i++){
            char ch = s.charAt(i);

            end = Math.max(end , last[ch - 'a']);

            if(i==end){
                ans.add(end-start+1);
                start = i+1;
            }
        }
        return ans;
    }
}