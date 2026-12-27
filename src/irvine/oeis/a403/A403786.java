package irvine.oeis.a403;

import irvine.math.z.Z;

/**
 * A403786 allocated for Stefano Spezia.
 * @author Sean A. Irvine
 */
public class A403786 extends A403785 {

  private long mN = 0;

  @Override
  public Z next() {
    return t(++mN, mN - 1);
  }
}
