class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i:nums)
        {
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(int i:map.keySet())
        {
            int n=map.get(i);
            if(n>nums.length/2)
            {
                
                return i;
            }
        }
      return -1;
    }
}