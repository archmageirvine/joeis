package irvine.oeis.a238;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A238490 Odd primes p that divide a Lucas quotient studied by H. C. Williams: A001353(p - (3/p))/p, where (3/p) is a Jacobi symbol.
 * @author Georg Fischer
 */
public class A238490 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();

  // Montgomery product for odd positive m. The low halves of x*y and
  // t*m agree, so subtract the unsigned high halves to divide by 2^64.
  private static long product(final long x, final long y, final long m, final long inv) {
    final long t = x * y * inv;
    final long d = Math.multiplyHigh(x, y) - (Math.multiplyHigh(t, m) + (t < 0 ? m : 0));
    return d < 0 ? d + m : d;
  }

  private static long subtract(final long x, final long y, final long m) {
    return x < y ? x - y + m : x - y;
  }

  private static boolean divides(final long p, final long n) {
    final long m = p * p;
    long inv = m;
    for (int j = 0; j < 5; ++j) {
      inv *= 2 - m * inv;
    }
    // Maintain U(k), U(k+1) scaled by 2^64. U(2k) = 2*U(k)*(U(k+1)-2*U(k))
    // and U(2k+1) = U(k+1)^2 - U(k)^2.
    long x = 0;
    final long half = Long.MAX_VALUE % m + 1;
    long y = LongUtils.modAdd(half, half, m);
    for (long bit = Long.highestOneBit(n); bit != 0; bit >>>= 1) {
      final long twice = LongUtils.modAdd(x, x, m);
      final long even = product(twice, subtract(y, twice, m), m, inv);
      final long odd = product(LongUtils.modAdd(x, y, m), subtract(y, x, m), m, inv);
      if ((n & bit) == 0) {
        x = even;
        y = odd;
      } else {
        x = odd;
        final long t = LongUtils.modAdd(odd, odd, m);
        y = subtract(LongUtils.modAdd(t, t, m), even, m);
      }
    }
    return x == 0;
  }

  private static boolean dividesLarge(final long p, final long n) {
    final Z m = Z.valueOf(p).square();
    Z x = Z.ZERO;
    Z y = Z.ONE;
    for (long bit = Long.highestOneBit(n); bit != 0; bit >>>= 1) {
      final Z even = x.multiply2().multiply(y.subtract(x.multiply2())).mod(m);
      final Z odd = y.square().subtract(x.square()).mod(m);
      x = (n & bit) == 0 ? even : odd;
      y = (n & bit) == 0 ? odd : odd.multiply(4).subtract(even).mod(m);
    }
    return x.isZero();
  }

  @Override
  public Z next() {
    while (true) {
      final long p = mPrimes.nextPrime();
      // For p = 3, U(3) = 15 is not divisible by 9.
      if (p > 3) {
        final long r = p % 12;
        final long n = r == 1 || r == 11 ? p - 1 : p + 1;
        if (p <= Long.MAX_VALUE / p ? divides(p, n) : dividesLarge(p, n)) {
          return Z.valueOf(p);
        }
      }
    }
  }
}
