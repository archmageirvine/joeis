package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A196443 a(n) = the sum of GCQ_A(n, k) for 1 &lt;= k &lt;= n (see definition in comments).
 * @author Gregory Morse
 */
public class A196443 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (long k = 3; k <= mN; ++k) {
      sum = sum.add(A196437.gcq(mN, k));
    }
    return sum;
  }
}
