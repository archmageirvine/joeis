package irvine.oeis.a309;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A309556 Composite numbers m such that m divides Sum_{k=1..m-1} (lcm(1,2,...,(m-1)) / k)^2.
 * @author Georg Fischer
 */
public class A309556 extends Sequence1 {

  private long mN = 3;

  private boolean test(final long m, final long p, final long mod) {
    // Drop the p-free part of the lcm, a unit modulo mod. Group the
    // denominators by v_p(k), starting with the largest possible value.
    long q = p;
    while (q <= (m - 1) / p) {
      q *= p;
    }
    long sum = 0;
    for (long weight = 1; weight < mod; weight *= p * p, q /= p) {
      final long limit = (m - 1) / q;
      for (long j = 1; j <= limit; ++j) {
        if (j % p != 0) {
          final long inv = LongUtils.modInverse(j, mod);
          sum = (sum + (inv * inv % mod) * weight) % mod;
        }
      }
    }
    return sum == 0;
  }

  private boolean is(final long m) {
    long r = m;
    for (long p = 3; p * p <= r; p += 2) {
      if (r % p == 0) {
        long mod = 1;
        do {
          mod *= p;
          r /= p;
        } while (r % p == 0);
        if (!test(m, p, mod)) {
          return false;
        }
      }
    }
    return r != m && (r == 1 || test(m, r, r));
  }

  @Override
  public Z next() {
    // Even m fail modulo 2: only the highest power of 2 contributes.
    while (true) {
      mN = Math.toIntExact(mN + 2);
      if (is(mN)) {
        return Z.valueOf(mN);
      }
    }
  }
}
