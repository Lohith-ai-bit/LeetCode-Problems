class Solution {
    public int firstMatchingIndex(String s) {
        
        int n=s.length();
        int count=-1;
        if(n==0 ||n==1) return 0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)==s.charAt(n-i-1))
            if(count==-1){
                count=i;
                break;
            }
           
        }
        return count;
    }
}