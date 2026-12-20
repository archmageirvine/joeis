package irvine.oeis.a377;

import java.util.BitSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A377736 Numbers k such that k, k+1 and k+2 are all terms in A377732.
 * @author Georg Fischer
 */
public class A377736 extends Sequence1 {

  private static final int SIZE = 1 << 25;
  private final BitSet mCandidates = new BitSet(SIZE + 2);
  private long mStart = 1;
  private int mIndex = -1;

  private void sieve() {
    mCandidates.clear();
    // A qualifying product has the form d * (s^2 - d), with d the
    // smaller central divisor. Include two extra positions across the boundary.
    final long end = Math.addExact(mStart, SIZE + 1);
    for (long d = 1; d <= end / d; ++d) {
      final long min = Math.max(2 * d - 1, (mStart - 1) / d + d);
      final long max = end / d + d;
      for (long s = Functions.SQRT.l(min) + 1; s <= max / s; ++s) {
        mCandidates.set((int) (d * (s * s - d) - mStart));
      }
    }
  }

  private boolean is(final long n) {
    final Z[] div = Jaguar.factor(n).divisorsSorted();
    return div[(div.length - 1) / 2].add(div[div.length / 2]).isSquare();
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex < 0) {
        sieve();
        mIndex = 0;
      }
      final int k = mCandidates.nextSetBit(mIndex);
      if (k < 0 || k >= SIZE) {
        mStart += SIZE;
        mIndex = -1;
      } else {
        mIndex = k + 1;
        if (mCandidates.get(k + 1) && mCandidates.get(k + 2)) {
          final long n = mStart + k;
          if (is(n) && is(n + 1) && is(n + 2)) {
            return Z.valueOf(n);
          }
        }
      }
    }
  }
}
