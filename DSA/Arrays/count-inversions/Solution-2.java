class Solution {
    public long numberOfInversions(int[] nums) {
        int n=nums.length;
         return mergesort(nums,0,n-1);
    }
    private long mergesort(int[]nums,int low,int high){
        if(low>=high) return 0;
        long count=0;
        int mid=(low+high)/2;
        count+=mergesort(nums,low,mid);
        count+=mergesort(nums,mid+1,high);
        count+=merge(nums,low,mid,high);
        return count;
    }
    private long merge(int[]nums,int low,int mid,int high){
        List<Integer>temp=new ArrayList<>();
        int left=low;
        int right=mid+1;
        long count=0;
        while(left<=mid && right<=high){
            if(nums[left]<=nums[right]){
                temp.add(nums[left++]);
            }
            else{
                count+=(mid-left+1);
                temp.add(nums[right++]);
            }
        }
        while(left<=mid){
            temp.add(nums[left++]);
        }
        while(right<=high){
            temp.add(nums[right++]);
        }
        for(int i=low;i<=high;i++){
            nums[i]=temp.get(i-low);
        }
        return count;
    }
}