class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        HashMap<Integer , Integer> hm = new HashMap<>();
        LinkedList<Integer> ls = new LinkedList<>();
        int max = 0;
        for(int i = 0 ; i<n ;i++){
            int count = hm.getOrDefault(nums[i], 0)+1;
            hm.put(nums[i], count);


        }
        for(int key: hm.keySet()){
            if(hm.get(key)>n/3){
                ls.add(key);
            }
        }
        return ls;
        
    }
}