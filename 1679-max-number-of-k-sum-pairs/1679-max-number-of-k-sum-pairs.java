class Solution {
    public int maxOperations(int[] nums, int k) {
        Map<Integer, Integer> map=new HashMap<>();
        int operations=0;
        for(int num:nums){
            int complement=k-num;
            int count=map.getOrDefault(complement,0);
            if(count>0){
                operations++;
                map.put(complement,count-1);
            }else{
                map.put(num,map.getOrDefault(num, 0)+1);
            }
        }
        return operations;
    }
}