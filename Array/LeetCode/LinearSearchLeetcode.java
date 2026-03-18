public class LinearSearchLeetcode {
    public static void main(String[] args) {
        // Question: Count numbers that contain even number of digits
        int[] nums = {12, 345, 2, 6, 7896};
        System.out.println(findnumber(nums));// Expected output = 2
        System.out.println(digit2(436543 ));
    }

    static int findnumber(int[] nums) {
        int count = 0;
        for (int num : nums) {
            if (even(num)) {
                count++;
            }
        }
        return count;
    }

    static boolean even(int num) {
        int numberofdigit = digit2(num);
        return numberofdigit % 2 == 0;
    }
//    for taking digit there are two method 1. digit2 one using formula and 2.digits
    static int digit2(int num){
        return (int)(Math.log10(num))+1;
    }


//    static int digits(int num) {
//        if(num==0){
//         return 1;
//        }
//        if (num<=0){
//            return num*-1;
//        }
//        int  count = 0;
//        while (num > 0) {
//            count++;
//            num = num / 10;
//        }
//        return count;   // ✅ Corrected (was `return num;`)
//    }
}
