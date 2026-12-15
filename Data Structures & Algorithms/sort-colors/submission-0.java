class Solution {
    public void sortColors(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
    }
    public void mergeSort(int[] nums, int l, int r) {
         if (l >= r) return;  
        int midPoint = l +(r-l) / 2;
        mergeSort(nums, l, midPoint);
        mergeSort(nums, midPoint + 1, r);
        merge(nums, l, midPoint, r);
    }
    public void merge(int[] nums, int l, int m, int r) {
        int i = l;
        int j = m + 1;
        ArrayList<Integer> temp = new ArrayList<>();
        while (i <= m && j <= r) {
            if (nums[i] <= nums[j]) {
                temp.add(nums[i]);
                i++;
            } else {
                temp.add(nums[j]);
                j++;
            }
        }

        while (i <= m) {
            temp.add(nums[i]);
            i++;
        }

        while (j <= r) {
            temp.add(nums[j]);
            j++;
        }

        for (i = l; i <= r; i++) {
            nums[i] = temp.get(i - l);
        }
    }
}