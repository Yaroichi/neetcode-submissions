class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> hashset = new HashSet<>();
        for(int i =0;i<nums.length;i++){
            if(hashset.contains(nums[i])){
                return true;
            }
            if(!hashset.contains(nums[i])){
                hashset.add(nums[i]);
                // System.out.println(hashset.toString());
            }
            
        }

        return false;
    }
}