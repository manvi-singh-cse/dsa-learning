public class check_i_bit_is_set {
    public static boolean checkibitisset(int n, int i) {
        if ((n & (1 << i)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        int x = 7;
        int i = 0;
        boolean result = checkibitisset(x, i);
        if (result) {
            System.out.println("bit at position " + i + " is set");
        } else {
            System.out.println("bit at position " + i + " is not set");
        }

    }
}
