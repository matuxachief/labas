package labs.labs6;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLong()) return;
        long n = scanner.nextLong();
        long w = scanner.nextLong();
        long h = scanner.nextLong();

        long left = 1;
        long right = Math.max(n * w, n * h);

        long ans = right;

        while (left <= right) {
            long mid = left + (right - left) / 2;

            long vshiriny = mid / w;
            long vvisoty = mid / h;

            if (vshiriny > 0 && vvisoty > 0 && vshiriny >= (n + vvisoty - 1) / vvisoty) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(ans);
        scanner.close();
    }
}