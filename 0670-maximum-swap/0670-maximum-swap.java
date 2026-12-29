class Solution {
    public int maximumSwap(int num) {

       char[]arr =  String.valueOf(num).toCharArray();

       int n = arr.length ;

       for(int i=0;i<n ;i++){
        int max = i;

        for(int j = i+1 ; j<arr.length ; j++){
            if(arr[j]>=arr[max]){
                max = j;
            }
        }

        if(arr[max]>arr[i]){
             char temp = arr[i];
                arr[i] = arr[max];
                arr[max] = temp;

                break;
        }
       }

        return Integer.parseInt(new String(arr));
        
    }
}