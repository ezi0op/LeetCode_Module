class Solution {
    public int findMirrorException(int[] nums) {

      Set<Long> set=new HashSet<>();
        for(int num:nums){
            set.add((long)num);
            
        }

        for(int num:nums){
            if(!set.contains(revNum(num))){
                return num;
            }
        }
        
        return -1;
        
    }

    private long revNum(int n){
        long rev=0;
        while(n!=0){
            int dig=n%10;
            rev=rev*10+dig;
            n/=10;
        }
        return rev;
    }
}