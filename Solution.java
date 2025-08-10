import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int req1 = scanner.nextInt();
        int t1 = scanner.nextInt();
        int req2 = scanner.nextInt();
        int t2 = scanner.nextInt();

        long result = getMinUpgradationTime(req1, t1, req2, t2);
        System.out.println(result);
        
        scanner.close();
    }

    public static long getMinUpgradationTime(int req1, int t1, int req2, int t2) {
        int up1 = 0, up2 = 0;
        long time = 0;

        while (up1 < t1 || up2 < t2) {
            time++;

            boolean req1Blocked = (time % req1 == 0);
            boolean req2Blocked = (time % req2 == 0);

            if (req1Blocked || req2Blocked) continue;

            if (up1 < t1) {
                up1++;
            } else if (up2 < t2) {
                up2++;
            }
        }

        return time;
    }
}
