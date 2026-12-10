class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] op : operations) {
            int index = map.remove(op[0]);
            map.put(op[1], index);
            nums[index] = op[1];
        }

        return nums;
    }
}
