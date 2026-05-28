class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numsUnique = new HashSet<>();

        if (nums.length == 0) return 0;

        int max = 1;

        for(int i = 0; i < nums.length; i++) {
            if (numsUnique.contains(nums[i])) continue;

            numsUnique.add(nums[i]);
            int newMax = 1;
            int currentNum = nums[i];

            while (numsUnique.contains(currentNum - 1)) {
                newMax++;
                currentNum--;
            }

            currentNum = nums[i];
            while (numsUnique.contains(currentNum + 1)) {
                newMax++;
                currentNum++;
            }

            if (newMax>=max) max = newMax;
        }

        return max;

    }
}