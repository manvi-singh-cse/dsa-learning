public class remove_last_set_bit {
    public static int removeLastSetBit(int n) {
        n = n & (n - 1);
        return n;
    }

    public static void main(String[] args) {
        int x = 12;
        int result = removeLastSetBit(x);
        System.out.println("Removing last set from " + x + " results to " + result);
    }
}
