package irvine.oeis.a225;

import irvine.math.group.MatrixPrimaryCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A225371 a(n) = number of squares in M(n,2), the ring of n X n matrices over GF(2).
 * @author Gregory Morse
 */
public class A225371 extends Sequence0 {

  private final MatrixPrimaryCounts mCounts = new MatrixPrimaryCounts(2, MatrixPrimaryCounts.Mode.BINARY_SQUARE, 1, Integer.MAX_VALUE);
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
