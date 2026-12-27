package irvine.oeis.a257;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A257641 Central terms of triangle A103284.
 * @author Gregory Morse
 */
public class A257641 extends Sequence0 {

  private Z[] mRow = {Z.ONE};

  private void advance() {
    final Z[] next = Arrays.copyOf(mRow, mRow.length + 1);
    next[mRow.length] = mRow[mRow.length - 1];
    for (int k = 1; k < mRow.length; ++k) {
      next[k] = mRow[k - 1].add(mRow[k]);
    }
    // Only the final coefficient can be out of order.
    Arrays.sort(next);
    mRow = next;
  }

  @Override
  public Z next() {
    final Z center = mRow[mRow.length / 2];
    advance();
    advance();
    return center;
  }
}
