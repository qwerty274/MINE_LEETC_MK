class Solution {
    
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
    
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long lab = lcm(la, lb);
        long lac = lcm(la, lc);
        long lbc = lcm(lb, lc);
        long labc = lcm(lab, lc);
        
        // Tighter lower bound: at least n/a, n/b, or n/c ugly numbers exist
        long lo = 1;
        long hi = Math.min(la * n, Math.min(lb * n, lc * n));
        
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            
            long count = mid / la + mid / lb + mid / lc
                       - mid / lab - mid / lac - mid / lbc
                       + mid / labc;
            
            if (count < n) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        
        return (int) lo;
    }
}