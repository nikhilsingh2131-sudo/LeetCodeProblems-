class Solution {
    public String restoreString(String s, int[] indices) {

        char []arr = new char[s.length()];

        for(int i =0 ; i<s.length();i++){
            char ch = s.charAt(i);
            int pos = indices[i];
            arr[pos] = ch;
        }

        StringBuilder sb = new StringBuilder();

        for(int i =0 ; i< arr.length ;i++){
            sb.append(arr[i]);
        }

        return sb.toString();

        
    }
}