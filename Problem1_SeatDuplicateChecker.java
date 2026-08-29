public class Problem1_SeatDuplicateChecker {

    static void checkDuplicateSeats(int[] seatNumbers) {
        int n = seatNumbers.length;
        boolean[] alreadyReported = new boolean[n];
        boolean foundDuplicate = false;

        for (int i = 0; i < n; i++) {
            if (alreadyReported[i]) {
                continue; 
            }
            boolean matchedHere = false;
            for (int j = i + 1; j < n; j++) {
                if (seatNumbers[i] == seatNumbers[j]) {
                    matchedHere = true;
                    alreadyReported[j] = true; }
            }
            if (matchedHere) {
                System.out.println("Duplicate Seat Number Found: " + seatNumbers[i]);
                foundDuplicate = true;
            }
        }

        if (!foundDuplicate) {
            System.out.println("No Duplicate Seats Found");
        }
    }

    public static void main(String[] args) {
        System.out.println("Test 1:");
        checkDuplicateSeats(new int[]{101, 102, 103, 102, 105});

        System.out.println("\nTest 2:");
        checkDuplicateSeats(new int[]{101, 102, 103, 104, 105});
    }
}