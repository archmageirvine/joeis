package irvine.oeis.a326;

import java.util.TreeMap;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A326378 Numbers m such that beta(m) = tau(m)/2 - 2 where beta(m) is the number of Brazilian representations of m and tau(m) is the number of divisors of m.
 * @author Gregory Morse
 */
public class A326378 extends Sequence1 {

  private final int mDelta;
  private final boolean mComposite;
  private final TreeMap<Long, Integer> mCounts = new TreeMap<>();
  private long mLimit = 1;
  private long mN = 1;

  /** Construct the sequence. */
  public A326378() {
    this(-2, false);
  }

  /**
   * Construct the sequence.
   * @param delta excess over half the number of divisors
   * @param composite restrict to non-oblong composites
   */
  protected A326378(final int delta, final boolean composite) {
    mDelta = delta;
    mComposite = composite;
  }

  private void extend() {
    final long end = Math.addExact(mLimit, Math.min(1L << 23, mLimit));
    // Sieve repdigits of length at least three, in the interval (mLimit, end].
    for (long b = 2; b <= (end - 1) / (b + 1); ++b) {
      long r = b * b + b + 1;
      while (true) {
        final long last = Math.min(b - 1, end / r);
        for (long d = mLimit / r + 1; d <= last; ++d) {
          mCounts.merge(d * r, 1, Integer::sum);
        }
        if (r > (end - 1) / b) {
          break;
        }
        r = r * b + 1;
      }
    }
    mLimit = end;
  }

  @Override
  public Z next() {
    while (true) {
      if (mN == mLimit) {
        extend();
      }
      if (mDelta >= 0 && mCounts.isEmpty()) {
        mN = mLimit;
        continue;
      }
      mN = mDelta < 0 ? mN + 1 : mCounts.firstKey();
      final Integer count = mCounts.remove(mN);
      final int longer = count == null ? 0 : count;
      // Each strict factor pair gives a two-digit representation except
      // (1,n) and consecutive factors. The two exceptions coincide at n=2.
      if (longer >= mDelta + 1 && !Predicates.SQUARE.is(mN)) {
        final boolean oblong = mN > 2 && Predicates.OBLONG.is(mN);
        if (longer == mDelta + (oblong ? 2 : 1) && (!mComposite || (!oblong && !Predicates.PRIME.is(mN)))) {
          return Z.valueOf(mN);
        }
      }
    }
  }
}
