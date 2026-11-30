class Solution {
    public int reverseBits(int n) {

        int ans =0;

        for(int i =0 ; i<32 ; i++){

            // find last bit
            int bits = n&1;

            //add last bits
            ans = (ans<<1)|bits;
            
            // remove last bits
            n = n>>1;
        }
        return ans ;
    }
}