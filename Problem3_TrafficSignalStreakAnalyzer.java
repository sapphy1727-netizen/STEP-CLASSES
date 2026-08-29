public class Problem3_TrafficSignalStreakAnalyzer {

    static void findLongestStreak(String signalLog) {
        int n = signalLog.length();
        if (n == 0) {
            System.out.println("Empty signal log");
            return;
        }

        char longestColor = signalLog.charAt(0);
        int longestLength = 1;

        char currentColor = signalLog.charAt(0);
        int currentLength = 1;

        for (int i = 1; i < n; i++) {
            if (signalLog.charAt(i) == currentColor) {
                currentLength++;
            } else {
                currentColor = signalLog.charAt(i);
                currentLength = 1;
            }

            if (currentLength > longestLength) {
                longestLength = currentLength;
                longestColor = currentColor;
            }
        }

        System.out.println("Longest Streak: '" + longestColor + "' repeated " + longestLength + " times");
    }

    public static void main(String[] args) {
        System.out.println("Test 1:");
        findLongestStreak("RRGGGYRR");

        System.out.println("\nTest 2:");
        findLongestStreak("RRRRYYGG");
    }
}