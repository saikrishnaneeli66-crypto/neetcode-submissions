class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int[] arr=new int[k];
        
        for(int i=0;i<k;i++){
        int maxValue=Integer.MIN_VALUE;
        int maxKey=0;
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()>maxValue)
            {
                maxValue=entry.getValue();
                maxKey=entry.getKey();
            }

            
        }
        
        
           arr[i]=maxKey;
             map.remove(maxKey,maxValue);
             
        }
         
        return arr;
        
    }
}
