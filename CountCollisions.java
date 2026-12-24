public class CountCollisions {
    public int monkeyMove(int n) {
        long mod = 1000000007;

        long total = 1;
        long base = 2;

        while (n > 0) {
            if (n % 2 == 1) {
                total = (total * base) % mod;
            }

            base = (base * base) % mod;
            n /= 2;
        }

        return (int) ((total - 2 + mod) % mod);
    }
}