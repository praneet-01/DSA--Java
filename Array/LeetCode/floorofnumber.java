//same as ceiling no just reeturn the arr[end ] because it will be thw no lesser than the target and greatest in the array among them
public class floorofnumber {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 14, 16, 18};
        int target = 14   ;
        System.out.println(ceilingnumber(arr, target));
    }

    static int ceilingnumber(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        boolean isAsc = arr[start] < arr[end];
//        if (target > arr[end]) {
//            return -1;
//        }
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return arr[mid];
            }
            if (isAsc == true) {
                if (arr[mid] > target) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (arr[mid] > target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }

        }
        return arr[end];

    }
}
  