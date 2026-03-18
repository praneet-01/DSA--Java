import java.util.Arrays;

public class SearchIn2DArray {
    public static void main(String[] args) {
        int [][]arr={
                {23,4,1},
                {18,12,3,9},
                {78,99,34,56},
                {18,12}
        };
        int target=34;
        int[] ans = search(arr,target);
        System.out.println(Arrays.toString(ans));
        System.out.println(max(arr));
    }
    static int []search(int [][]arr,int target){
        for (int i = 0; i < arr.length ; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if(arr[i][j]==target){
                return new int[]{i,j};


                }
            }
        }
        return new int[]{-1,-1};

    }
//    max elemnt in 2D array
    static int max(int[][]arr){
        int max=arr[0][0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if(arr[i][j]>max){
                    max=arr[i][j];
            }
        }
        }
       return max;
    }


}



//by string rreturn type

//
//public class SearchIn2DArray {
//    public static void main(String[] args) {
//        int [][]arr={
//                {23,4,1},
//                {18,12,3,9},
//                {78,99,34,56},
//                {18,12}
//        };
//        int target=34;
//        System.out.println(search(arr,target));  // prints (2,2)
//     }
//
//    static String search(int [][]arr,int target){   // ✅ return type is String
//        for (int i = 0; i < arr.length ; i++) {
//                    for (int j = 0; j < arr[i].length; j++) {
//                        if(arr[i][j]==target){
//                    return "(" + i + "," + j + ")";   // ✅ String return
//                }
//            }
//        }
//        return "Not found";   // ✅ String return
//
//    }
//}
//
//
//
