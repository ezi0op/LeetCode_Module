class Solution {
        int find(Map<Integer,Integer> map,int x){
            if(map.get(x)!=x){
                map.put(x,find(map,map.get(x)));
            }
            return map.get(x);
        }

    
    public int minOperations(int[] nums) {
        int[] n=nums;
        Map<Integer,Integer> map=new HashMap<>();
        for(int x:n){
            map.put(x,x);
        }

        int ops=0;
        for(int i=0;i<nums.length/2;i++){
            int a=find(map,n[i]);
            int b=find(map,n[nums.length-1-i]);

           
            if(a!=b){
                map.put(a,b);
                ops++;
            }
        }
        return ops;
    }
}