class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int count1 = 0;
        int count2 = 0;
        int candidate1 = 0;
        int candidate2 = 1;
        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1++;
            } else if (count2 == 0) {
                candidate2 = num;
                count2++;
            } else {
                count1--;
                count2--;
            }
        }
        // Second pass: Verify if candidates actually appear more than n/3 times
        List<Integer> result = new ArrayList<>();
        count1 = 0;
        count2 = 0;

        // Count actual occurrences of both candidates
        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            }
        }

        // Check if candidate1 appears more than n/3 times
        if (count1 > nums.length / 3) {
            result.add(candidate1);
        }

        // Check if candidate2 appears more than n/3 times
        if (count2 > nums.length / 3) {
            result.add(candidate2);
        }

        return result;
    }
}