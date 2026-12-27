package irvine.oeis.a346;

import irvine.math.group.MatrixPrimaryCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A346210 Number of n X n matrices over GF(2) whose characteristic polynomial is a product of (not necessarily distinct) linear factors, i.e., the characteristic polynomial has the form x^k(1+x)^(n-k) for some 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A346210 extends Sequence0 {

  private final MatrixPrimaryCounts mCounts = new MatrixPrimaryCounts(2, MatrixPrimaryCounts.Mode.ALL, 1, 1);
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
