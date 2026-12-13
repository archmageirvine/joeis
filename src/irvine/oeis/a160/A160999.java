package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A160999 Row sums of A027052.
 * @author Gregory Morse
 */
public class A160999 extends Sequence0 {

  private Z[] mRow = {};

  @Override
  public Z next() {
    if (mRow.length == 0) {
      mRow = new Z[] {Z.ONE};
      return Z.ONE;
    }
    // The width of row n of A027052 is 2*n+1. Retain only the
    // previous row when applying its three-term rule.
    final Z[] next = new Z[mRow.length + 2];
    next[0] = Z.ONE;
    next[1] = Z.ZERO;
    next[2] = Z.ONE;
    next[next.length - 1] = Z.ONE;
    Z sum = next.length == 3 ? Z.TWO : Z.THREE;
    for (int k = 3; k < next.length - 1; ++k) {
      next[k] = mRow[k - 3].add(mRow[k - 2]).add(mRow[k - 1]);
      sum = sum.add(next[k]);
    }
    mRow = next;
    return sum;
  }
}
