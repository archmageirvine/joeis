package irvine.oeis.a388;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A388149 Number of partial permutations of [2n] that have exactly n cycles.
 * @author Gregory Morse
 */
public class A388149 extends Sequence0 {

  private Z[] mPrevious = {};
  private Z[] mRow = {Z.ONE};
  private int mN = -1;

  private void advance() {
    final int n = mRow.length - 1;
    final Z[] next = new Z[n + 2];
    Arrays.fill(next, Z.ZERO);
    for (int k = 0; k <= n; ++k) {
      next[k] = next[k].add(mRow[k].multiply(2L * n + 1));
      next[k + 1] = next[k + 1].add(mRow[k]);
    }
    // Differentiate exp(x/(1-x))/(1-x)^y and retain just two rows.
    for (int k = 0; k < mPrevious.length; ++k) {
      next[k] = next[k].subtract(mPrevious[k].multiply((long) n * (n - 1)));
      next[k + 1] = next[k + 1].subtract(mPrevious[k].multiply(n));
    }
    mPrevious = mRow;
    mRow = next;
  }

  @Override
  public Z next() {
    if (++mN != 0) {
      advance();
      advance();
    }
    return mRow[mN];
  }
}
