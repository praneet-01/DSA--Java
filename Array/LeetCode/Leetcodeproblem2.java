import java.util.Scanner;

public class Leetcodeproblem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Example input size
        System.out.print("Enter number of persons: ");
        int persons = sc.nextInt();

        System.out.print("Enter number of accounts per person: ");
        int accountsCount = sc.nextInt();

        int[][] accounts = new int[persons][accountsCount];

        System.out.println("Enter wealth of each account:");
        for (int i = 0; i < persons; i++) {
            for (int j = 0; j < accountsCount; j++) {
                accounts[i][j] = sc.nextInt();
            }
        }

        // call function
        int maxWealth = maximumWealth(accounts);
        System.out.println("Maximum Wealth = " + maxWealth);
    }

    public static int maximumWealth(int[][] accounts) {
//        int ans = Integer.MIN_VALUE;
        int ans=accounts[0][0];
        for (int person = 0; person < accounts.length; person++) {
            int sum = 0;
            for (int account = 0; account < accounts[person].length; account++) {
                sum += accounts[person][account];
            }
            ans = Math.max(ans, sum); // cleaner
        }
        return ans;
    }
}
