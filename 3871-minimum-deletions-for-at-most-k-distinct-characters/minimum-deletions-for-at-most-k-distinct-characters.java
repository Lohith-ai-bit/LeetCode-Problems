class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
    int d=0;
    for(int i=0;i<freq.length;i++){
        if(freq[i]!=0){
            d++;
        }
    }   
    d=d-k;
    if(d<=0){
        return 0;
    }
    int mindel=0;
    int freeq=0;
    while(d>0){
        if(freq[freeq]!=0){
            mindel+=freq[freeq];
            d--;
            
        }
        freeq++;
        
            }
    return mindel;
    }
}