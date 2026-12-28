class Solution {
    public String optimalDivision(int[] nums) {
       StringBuilder sb = new StringBuilder();

       int n = nums.length;
       if(n==0){
        return " ";
       }

       if(n ==1){
        return nums[0] +"";
       }

       if(n==2){
        return nums[0]+"/"+nums[1];
       }

       sb.append(nums[0]);
       sb.append("/(");

    
        for(int i =1 ; i< n ;i++){

            sb.append(nums[i]);
            if(i != n-1){
                sb.append("/");
            }

        }

        sb.append(")");

        return sb.toString();
        
    }
}