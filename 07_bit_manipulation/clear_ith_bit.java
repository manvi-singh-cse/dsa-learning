public class clear_ith_bit {
    public static int clearIthBit(int n, int i) {
        n = n & (~(1 << i));
        return n;
    }

    public static void main(String[] args) {
        int x = 16;
        int i = 2;
        int result = clearIthBit(x, i);
        System.out.println("Clearing bit at position " + i + " in " + x + " results to " + result);
    }
}
