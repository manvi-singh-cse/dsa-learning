public class xor_of_range {
    public static int xorNumber(int n) {
        if (n % 4 == 1)
            return (1);
        else if (n % 4 == 2)
            return (n + 1);
        else if (n % 4 == 3)
            return (0);
        else
            return (n);
    }

    public static int xorRange(int start, int end) {
        return xorNumber(start - 1) ^ xorNumber(end);
    }

    public static void main(String[] args) {
        int start = 1;
        int end = 5;
        int result = xorRange(start, end);
        System.out.println("Xor of range (" + start + "," + end + ") is " + result);
    }
}
