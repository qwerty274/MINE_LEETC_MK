class Solution {
     void solve(int index, int[] arr, int target,
               List<Integer> current,
               List<List<Integer>> ans) {

        // Base case: target achieved
        if (target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Base case: no elements left
        if (index == arr.length) {
            return;
        }

        // PICK
        if (arr[index] <= target) {
            current.add(arr[index]);

            solve(index, arr, target - arr[index],
                  current, ans);

            // BACKTRACK
            current.remove(current.size() - 1);
        }

        // NOT PICK
        solve(index + 1, arr, target, current, ans);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, candidates, target,
              new ArrayList<>(), ans);

        return ans;
    }
}