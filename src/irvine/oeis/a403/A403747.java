package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a402.A402873;

/**
 * A403747 allocated for Andrew J. Morris.
 * @author Sean A. Irvine
 */
public class A403747 extends A402873 {

  private long mN = 0;

  @Override
  public Z next() {
    return new Q(super.next().multiply(6), Z.valueOf(4 * ++mN + 1).square().multiply(4 * mN - 1)).den();
  }
}
