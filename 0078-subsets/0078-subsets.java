class Solution {
    static void solve(int index,int[] nums,List<Integer>temp,List<List<Integer>> res){
        if(index==nums.length){
            res.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[index]);
        solve(index+1,nums,temp,res);

        temp.remove(temp.size()-1);
        solve(index+1,nums,temp,res);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res= new ArrayList<>();
        List<Integer> temp= new ArrayList<>();
        solve(0,nums,temp,res);
        return res;
    }
}