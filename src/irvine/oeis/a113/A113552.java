package irvine.oeis.a113;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A113552 Beginning with 1, least divisor of the previous term not included earlier, otherwise the least multiple of the previous term having at least one prime divisor coprime to it and not included earlier.
 * @author Gregory Morse
 */
public class A113552 extends Sequence1 {

  private final HashSet<Z> mUsed = new HashSet<>();
  private final HashSet<Z> mExhausted = new HashSet<>();
  private Z mLast = Z.ONE;

  // Every proper divisor divides some n/p. Once all divisors of n
  // have been used, that entire branch can be skipped permanently.
  private Z leastUnused(final Z n, final Z[] primes) {
    if (mExhausted.contains(n)) {
      return null;
    }
    Z best = mUsed.contains(n) ? null : n;
    for (final Z p : primes) {
      if (n.mod(p).isZero()) {
        final Z d = leastUnused(n.divide(p), primes);
        if (d != null && (best == null || d.compareTo(best) < 0)) {
          best = d;
        }
      }
    }
    if (best == null) {
      mExhausted.add(n);
    }
    return best;
  }

  protected boolean accept(final Z n, final long m) {
    return !n.mod(Functions.RAD.z(m)).isZero();
  }

  @Override
  public Z next() {
    final Z d = leastUnused(mLast, Jaguar.factor(mLast).toZArray());
    if (d != null) {
      mLast = d;
      mUsed.add(d);
    } else {
      for (long m = 2; ; ++m) {
        if (accept(mLast, m) && mUsed.add(mLast.multiply(m))) {
          mLast = mLast.multiply(m);
          break;
        }
      }
    }
    return mLast;
  }
}
