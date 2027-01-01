package irvine.oeis.a138;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A138791 Least number k such that A070635(k) = n.
 * @author Gregory Morse
 */
public class A138791 extends Sequence0 {

  private int mN = -1;
  private final Set<Long> mFailed = new HashSet<>();

  // Try digits in increasing order for a fixed length and digit sum.
  private Z search(final int left, final int sum, final int mod, final int rem, final Z prefix) {
    if (left == 0) {
      return rem == mN ? prefix : null;
    }
    final long key = ((long) left * (mod + 1) + sum) * mod + rem;
    if (mFailed.contains(key)) {
      return null;
    }
    final Z next = prefix.multiply(10);
    for (int d = Math.max(prefix.isZero() ? 1 : 0, sum - 9 * (left - 1)); d <= Math.min(9, sum); ++d) {
      final Z res = search(left - 1, sum - d, mod, (10 * rem + d) % mod, next.add(d));
      if (res != null) {
        return res;
      }
    }
    mFailed.add(key);
    return null;
  }

  @Override
  public Z next() {
    ++mN;
    for (int len = mN / 9 + 1; ; ++len) {
      Z best = null;
      for (int s = mN + 1; s <= 9 * len; ++s) {
        // k and s agree modulo 9, so gcd(s, 9) must divide n.
        if (s % 3 == 0 && mN % (s % 9 == 0 ? 9 : 3) != 0) {
          continue;
        }
        mFailed.clear();
        final Z res = search(len, s, s, 0, Z.ZERO);
        if (res != null && (best == null || res.compareTo(best) < 0)) {
          best = res;
        }
      }
      if (best != null) {
        return best;
      }
    }
  }
}
