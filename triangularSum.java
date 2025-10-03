class Solution {
    public int helper(int[] arr){
        if(arr.length == 1)return arr[0];
        int[] newNums = new int[arr.length-1];
        for(int i = 0; i < arr.length-1; i++){
            newNums[i] = (arr[i] + arr[i+1]) % 10;
        }
        return helper(newNums);
    }
    public int triangularSum(int[] nums) {
        return helper(nums);
    }
}
