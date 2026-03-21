public class LeetcodeFIrstandLastPositionInSortedArr {
    public static void main(String[] args) {
        int[] nums = {5, 7, 7,8, 8, 8, 10};
        int target = 8;
        int[] result = searchRange(nums, target);
        System.out.println("[" + result[0] + ", " + result[1] + "]");
    }

    public static int[] searchRange(int[] nums, int target) {
        int []ans = {-1, -1};
        int start = search(nums, target, true);
        int end = search(nums, target, false);
        ans[0] = start;
        ans[1] = end;
        return ans;
    }

    // made static
    public static int search(int[] nums, int target, boolean findStartIndex) {
        int ans = -1;
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] > target) {
                end = mid - 1;
            } else if (nums[mid] < target) {
                start = mid + 1;
            } else {
                // potential answer
                ans = mid;
                if (findStartIndex ==true) {
                    end = mid - 1;  // keep searching left
                } else {
                    start = mid + 1; // keep searching right
                }
            }
        }
        return ans;
    }
}
