class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) { 
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> path=new ArrayList<>();
        backtrack(res,path,nums,target,0);
        return res;
    }

    public void backtrack(List<List<Integer>> res,List<Integer>path,int[]nums,int target,int index)
    {
        if(target==0){res.add(new ArrayList<>(path));}
        if(target<0)return;
        for(int i=index;i<nums.length;i++)
        {
            path.add(nums[i]);
            backtrack(res,path,nums,target-nums[i],i);
            path.remove(path.size()-1);
        }
    }
}
