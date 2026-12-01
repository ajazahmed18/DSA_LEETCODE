class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long l=1,r=2000000000L;
        long ab=lcm(a,b);
        long ac=lcm(a,c);
        long bc=lcm(b,c);
        long abc=lcm(ab,c);
        while(l<r) {
            long mid=(l+r)/2;
            long count=mid/a+mid/b+mid/c
                      -mid/ab-mid/ac-mid/bc
                      +mid/abc;
            if(count>=n) {
                r=mid;
            }
            else {
                l=mid+1;
            }
        }
        return (int)l;
    }
    long gcd(long a,long b) {
        if(b==0) {
            return a;
        }
        return gcd(b,a%b);
    }
    long lcm(long a,long b) {
        return (a/gcd(a,b))*b;
    }
}