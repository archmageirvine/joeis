package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000669;

/**
 * A058534 A 3-way generalization of series-parallel networks with n unlabeled edges.
 * @author Sean A. Irvine
 */
public class A058534 extends Sequence0 {

  // By symmetry each of the three components satisfies the A000669 recurrence.
  private final A000669 mComponent = new A000669();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    final Z t = mComponent.next();
    return mN == 1 ? t : t.multiply(3);
  }
}
