public class xor_of_range {
    public static int xorRange(int start, int end) {
        int xor = 0;
        for (int i = start; i <= end; i++) {
            xor = xor ^ i;
        }
        return xor;
    }

    public static void main(String[] args) {
        int start = 1;
        int end = 4;
        int result = xorRange(start, end);
        System.out.println("Xor of range (" + start + "," + end + ") is " + result);
    }
}
