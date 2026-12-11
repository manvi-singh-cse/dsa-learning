public class set_ith_bit {
    public static int setIthBit(int n, int i) {
        n = n | (1 << i);
        return n;
    }

    public static void main(String[] args) {
        int x = 4;
        int i = 3;
        int result = setIthBit(x, i);
        System.out.println("Setting bit at position " + i + " in " + x + " results to " + result);
    }
}
