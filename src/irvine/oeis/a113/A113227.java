package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A113227 Number of permutations of [n] avoiding the pattern 1-23-4.
 * @author Gregory Morse
 */
public class A113227 extends Sequence0 {

  private Z[] mRow;

  @Override
  public Z next() {
    if (mRow == null) {
      mRow = new Z[] {Z.ONE};
      return Z.ONE;
    }
    // Callan's recurrence, using a single suffix sum for the old row.
    final Z[] next = new Z[mRow.length + 1];
    next[0] = Z.ZERO;
    Z suffix = Z.ZERO;
    Z total = Z.ZERO;
    for (int k = mRow.length; k > 0; --k) {
      if (k < mRow.length) {
        suffix = suffix.add(mRow[k]);
      }
      final Z count = mRow[k - 1].add(suffix.multiply(k));
      next[k] = count;
      total = total.add(count);
    }
    mRow = next;
    return total;
  }
}
