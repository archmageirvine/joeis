package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a057.A057655;

/**
 * A402873 Number of integer lattice points (x,y,z) satisfying (2*x*(4*n + 1))^2 + (2*y*(4*n - 1))^2 + (2*z*(4*n - 1))^2 &lt;= ((4*n - 1)*(4*n + 1))^2.
 * @author Sean A. Irvine
 */
public class A402873 extends Sequence1 {

  private final DirectSequence mA = DirectSequence.create(new A057655());
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    final Z m1s = Z.valueOf(4 * mN - 1).square();
    final Z p1s = Z.valueOf(4 * mN + 1).square();
    for (long x = 1; x < 2 * mN; ++x) {
      sum = sum.add(mA.a(p1s.multiply(m1s.subtract(4 * x * x)).divide(m1s.multiply(4))));
    }
    return sum.multiply2().add(mA.a(p1s.divide(4)));
  }
}
