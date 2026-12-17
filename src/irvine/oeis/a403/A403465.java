package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403465 allocated for Alexander Kritov.
 * @author Sean A. Irvine
 */
public class A403465 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN <= 2) {
      return Z.ZERO;
    }
    final Z m = Z.ONE.shiftLeft(mN - 1).subtract(1);
    if ((mN & 1) == 0) {
      return m.multiply(m.multiply2().subtract(1));
    }
    if ((mN & 3) == 3) {
      return m.multiply(m.subtract(1));
    }
    return m.square().subtract(1);
  }
}
