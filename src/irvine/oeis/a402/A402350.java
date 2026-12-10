package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A402350 The minimum number of trapezoids into which a regular n-gon can be divided.
 * @author Sean A. Irvine
 */
public class A402350 extends Sequence3 {

  private long mN = 2;

  @Override
  public Z next() {
    switch ((int) (++mN & 3)) {
      case 0:
        return Z.valueOf(mN / 2);
      case 2:
        return Z.valueOf(mN / 2 - 1);
      default:
        return Z.valueOf((mN + 3) / 2);
    }
  }
}
