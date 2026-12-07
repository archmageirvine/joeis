package irvine.oeis.a200;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A200404 Number of permutations of [n] avoiding the pattern 143-2.
 * @author Gregory Morse
 */
public class A200404 extends Sequence1 {

  private Z[] mOlder = {};
  private Z[] mPrevious = {};
  private Z mTotal = Z.ONE;

  @Override
  public Z next() {
    // Auli and Elizalde's recurrence for inversion sequences avoiding
    // consecutive 120, refined by the last entry.
    final int n = mPrevious.length + 1;
    final Z[] next = new Z[n];
    Z excluded = Z.ZERO;
    Z total = Z.ZERO;
    for (int k = n - 1; k >= 0; --k) {
      final int j = k + 1;
      if (j < mOlder.length) {
        excluded = excluded.add(mOlder[j].multiply(n - 2L - j));
      }
      next[k] = mTotal.subtract(excluded);
      total = total.add(next[k]);
    }
    mOlder = mPrevious;
    mPrevious = next;
    mTotal = total;
    return total;
  }
}
