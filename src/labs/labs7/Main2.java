package labs.labs7;

import java.io.*;
import java.util.*;

public class Main2 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("lis-input.txt"));
        int n = Integer.parseInt(reader.readLine().trim());
        String[] parts = reader.readLine().trim().split("\\s+");
        reader.close();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(parts[i]);
        }

        int[] tail = new int[n];
        int[] tailIndices = new int[n];
        int[] prev = new int[n];
        Arrays.fill(prev, -1);

        int length = 0;

        for (int i = 0; i < n; i++) {
            int x = a[i];
            int l = 0, r = length;
            while (l < r) {
                int mid = l + (r - l) / 2;
                if (tail[mid] < x) {
                    l = mid + 1;
                } else {
                    r = mid;
                }
            }

            tail[l] = x;
            tailIndices[l] = i;
            if (l > 0) {
                prev[i] = tailIndices[l - 1];
            }

            if (l == length) {
                length++;
            }
        }

        int[] ans = new int[length];
        int k = tailIndices[length - 1];
        for (int i = length - 1; i >= 0; i--) {
            ans[i] = a[k];
            k = prev[k];
        }

        BufferedWriter writer = new BufferedWriter(new FileWriter("lis-output.txt"));
        writer.write(length + "\n");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(ans[i]).append(i == length - 1 ? "" : " ");
        }
        writer.write(sb.toString() + "\n");
        writer.close();
    }
}