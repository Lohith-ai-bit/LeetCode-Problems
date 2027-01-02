class Solution {
    public int secondHighest(String s) {
        int max1=-1;
        int max2=-1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int inte = ch-'0';
                if(inte>max1){
                    max2=max1;
                    max1=inte;
                }
                else if(inte>max2 && inte<max1){
                        max2=inte;
                    }
                }
            
        }
        return max2;
    }
}