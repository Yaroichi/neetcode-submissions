class Solution {

    private ArrayList<Integer> findBiggestValueAndItsKey(HashMap<Integer,Integer> map){
        ArrayList<Integer> arraylist = new ArrayList<>();
        int biggestValue = 0;
        for(int value : map.values()){
            if(value > biggestValue){
                biggestValue = value;
            }
        }
        arraylist.add(biggestValue);

        for(int key : map.keySet()){
            if(map.get(key) == biggestValue){
                arraylist.add(key);
            }
        }
        return arraylist;
    }
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],1);
            }
            else if(map.containsKey(nums[i])){
                int value = map.get(nums[i]);
                value++;
                map.put(nums[i],value);
            }
        }

        int[] result = new int[k];
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0;i<result.length;i++){
            list = findBiggestValueAndItsKey(map);
            result[i] = list.get(1);
            map.remove(result[i]);
        }
        return result;
    }
}
