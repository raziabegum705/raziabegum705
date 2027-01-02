class Solution {
    public int secondHighest(String s) {
        int first=-1;
        int second=-1;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int d=c-'0';//converting char digit into its actual value by maing c-'0'=3 , ex -->('3'-'0'=3)
                if(d>first){
                    second=first;
                   first=d;
                }
                else if(d>second && d<first){
                    second=d;
                }
            }

        }
return second;
        
    }
}