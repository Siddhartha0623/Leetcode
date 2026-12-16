class Solution {
    public long maxProduct(int[] nums) {
        long frist=0;
        long sceond=0;
        for(int num:nums){
            long abs=Math.abs(num);
            if(abs>frist){
                sceond=frist;
                frist=abs;
            }else if(abs>sceond){
                sceond=abs;
            }
            
        }
        return frist*sceond*100000;
    }
}