class Solution {
    public int countValidStrings(int n, int k) {
        long Mod=1000000007;
        long ans=1;
        for(int i=0;i<n;i++){
            if(i<k){
                ans=(ans*26)%Mod;
            }else{
                ans=(ans*25)%Mod;
            }
            
        }
        return (int) ans;
    }
}