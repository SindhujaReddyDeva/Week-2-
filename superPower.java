class superPower {
    public int superPow(int a, int[] b) {
        int result = 1;
        a = a % 1337;

        for (int digit : b) {
            result = (modPow(result, 10) * modPow(a, digit)) % 1337;
        }

        return result;
    }

    private int modPow(int a, int k) {
        int result = 1;

        while (k > 0) {
            result = (result * a) % 1337;
            k--;
        }

        return result;
    }
}