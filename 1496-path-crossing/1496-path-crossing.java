class Solution {
    public boolean isPathCrossing(String path) {

     int x =0;
     int y =0;

     Set<String> set = new HashSet<>();
     set.add(x+","+y);

     for(char ch : path.toCharArray()){
        if(ch == 'E'){
            y++;
        }else if(ch=='W'){
            y--;
        }else if(ch=='N'){
            x++;
        }else{
            x--;
        }

        String position = x+","+y;

        if(set.contains(position)){
            return true ;
        }

        set.add(position);
     }

     return false;
    }
}