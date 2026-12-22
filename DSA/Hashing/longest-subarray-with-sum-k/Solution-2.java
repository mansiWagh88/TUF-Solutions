class Solution {
    public int longestSubarray(int[] nums, int k) {
       Map<Integer,Integer>preSumMap=new HashMap<>();
       int sum=0;
       int maxlen=0;
       for(int i=0;i<nums.length;i++){
        sum+=nums[i];
       
       if(sum==k){
        maxlen=Math.max(maxlen,i+1);
       }
       int rem=sum-k;
       if(preSumMap.containsKey(rem)){
        int len=i-preSumMap.get(rem);
        maxlen=Math.max(maxlen,len);
       }
       if(!preSumMap.containsKey(sum)){
        preSumMap.put(sum,i);
       }
       }
       return maxlen;
    }
}