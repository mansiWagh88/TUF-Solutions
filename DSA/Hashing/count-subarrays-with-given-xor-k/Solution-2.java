class Solution {
    public int subarraysWithXorK(int[] nums, int k) {
      int n=nums.length;
      int xr=0;
      HashMap<Integer,Integer>mpp=new HashMap<>();
      mpp.put(xr,mpp.getOrDefault(xr,0)+1);
            int count=0;
      for(int i=0;i<n;i++){
      xr=xr^nums[i];
      int x=xr^k;
      count+=mpp.getOrDefault(x,0);
      mpp.put(xr,mpp.getOrDefault(xr,0)+1);
    }
    return count;
    }
}