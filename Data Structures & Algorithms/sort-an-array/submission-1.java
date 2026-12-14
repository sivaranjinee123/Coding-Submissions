class Solution {
    public int[] sortArray(int[] nums) {
        int n=nums.length;
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        for(int i=0;i<n;i++){
            pq.add(nums[i]);
        }

        int[] res=new int[n];
        for(int i=0;i<n;i++){
            res[i]=pq.poll();
        }
        return res;
    }
}