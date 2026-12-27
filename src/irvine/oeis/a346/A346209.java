package irvine.oeis.a346;

import irvine.math.group.MatrixPrimaryCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A346209 Number of n X n matrices over GF(3) with no eigenvalues in GF(3), i.e., neither 0 nor 1 nor 2 is an eigenvalue.
 * @author Gregory Morse
 */
public class A346209 extends Sequence0 {

  private final MatrixPrimaryCounts mCounts = new MatrixPrimaryCounts(3, MatrixPrimaryCounts.Mode.ALL, 2, Integer.MAX_VALUE);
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
