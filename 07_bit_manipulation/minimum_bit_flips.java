public class minimum_bit_flips {
    public static int minBitFlips(int start, int goal) {
        int n = start ^ goal;
        int count = 0;
        while (n > 0) {
            n = n & (n - 1);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int start = 3;
        int end = 7;
        int result = minBitFlips(start, end);
        System.out.println("Minimum bits to flip from " + start + " to " + end + " is " + result);
    }
}
