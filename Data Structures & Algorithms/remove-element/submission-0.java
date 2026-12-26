class Solution {
    public int removeElement(int[] nums, int val) {
        int n = nums.length ;
        int count = 0;
        int st = 0 ;
        int k = 0;
        for(int i = 0 ; i<n ; i++){
            if(nums[i] != val){
                int temp = nums[st] ;
                nums[st++] = nums[i];
                nums[i] = temp;
            }else{
                k++;
            }
        }
        return n-k;
    }
}