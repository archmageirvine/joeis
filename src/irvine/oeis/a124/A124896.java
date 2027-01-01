package irvine.oeis.a124;

import java.util.BitSet;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A124896 Number of squarefree numbers of the form n^2 + k^2, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A124896 extends Sequence1 {

  private final BitSet mExcluded = new BitSet();
  private int mLimit;
  private long mN;

  private boolean squareFree(final long n) {
    if (n >= 1L << 28) {
      return Predicates.SQUARE_FREE.is(n);
    }
    if (n >= mLimit) {
      final int newLimit = Integer.highestOneBit((int) n) << 1;
      for (int d = 2; d * d < newLimit; ++d) {
        final int s = d * d;
        for (int k = Math.max(s, (mLimit + s - 1) / s * s); k < newLimit; k += s) {
          mExcluded.set(k);
        }
      }
      mLimit = newLimit;
    }
    return !mExcluded.get((int) n);
  }

  @Override
  public Z next() {
    ++mN;
    final long square = Math.multiplyExact(mN, mN);
    long count = 0;
    for (long k = 1; k <= mN; ++k) {
      if (squareFree(Math.addExact(square, k * k))) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
