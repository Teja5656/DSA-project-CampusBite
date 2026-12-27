import java.util.*;

public class CampusBite {
    static int[] time = {550, 580, 750, 755, 756, 770, 790, 960};
    static String[] cust = {"Ravi","Sita","Arun","Meena","Meena","Kiran","Ravi","Sita"};
    static String[] item = {"Dosa","Tea","Meals","Meals","Meals","Dosa","Tea","Dosa"};
    static int[] amt = {40, 10, 70, 70, 70, 40, 10, 40};

    // BINARY SEARCH, Big-O: O(log n)
    static int first(int x) {
        int lo = 0, hi = time.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (time[mid] < x) lo = mid + 1; else hi = mid;
        }
        return lo;
    }

    public static void main(String[] args) {
        Map<String, Integer> count = new HashMap<>(), last = new HashMap<>();
        int[] sum = new int[time.length + 1];
        int left = 0, rush = 0, start = 0;

        // Big-O: this loop is O(n) on average
        for (int i = 0; i < time.length; i++) {
            // HASHING / COUNTING
            if (count.containsKey(item[i]))
                count.put(item[i], count.get(item[i]) + 1);
            else
                count.put(item[i], 1);
            // PREFIX SUMS
            sum[i + 1] = sum[i] + amt[i];
            // SLIDING WINDOW
            while (time[i] - time[left] >= 60) left++;
            if (i - left + 1 > rush) { rush = i - left + 1; start = time[left]; }
            // HASHING (double-charge check)
            Integer prev = last.put(cust[i] + item[i], time[i]);
            if (prev != null && time[i] - prev <= 2)
                System.out.println("Check: " + cust[i] + " " + item[i]);
        }

        // MEMOISATION (simple caching, not full DP)
        Map<String, Integer> memo = new HashMap<>();
        String key = "720-780";
        if (!memo.containsKey(key))
            memo.put(key, sum[first(781)] - sum[first(720)]);
        int revenue = memo.get(key);

        System.out.println("Items: " + count);
        System.out.println("Revenue 12-1 pm: Rs " + revenue);
        System.out.printf("Rush: %d orders from %d:%02d%n", rush, start / 60, start % 60);
    }
}