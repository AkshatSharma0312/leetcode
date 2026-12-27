class Solution {

    public int sumDigits(int n) {
        if (n == 0) return 0;

        return n % 10 + sumDigits(n / 10);
    }

    public int addDigits(int n) {
        if (n <= 9) return n;

        return addDigits(sumDigits(n));
    }
}