package irvine.oeis.a346;

import irvine.math.group.MatrixPrimaryCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A346082 Number of cyclic n X n matrices over GF(2).
 * @author Gregory Morse
 */
public class A346082 extends Sequence0 {

  private final MatrixPrimaryCounts mCounts = new MatrixPrimaryCounts(2, MatrixPrimaryCounts.Mode.CYCLIC, 1, Integer.MAX_VALUE);
  private int mN = -1;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z value : mCounts.row(++mN)) {
      sum = sum.add(value);
    }
    return sum;
  }
}
