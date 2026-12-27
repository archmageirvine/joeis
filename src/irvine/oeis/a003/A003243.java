package irvine.oeis.a003;

import irvine.math.z.Z;

/**
 * A003243 Number of partially achiral trees with n nodes.
 * @author Sean A. Irvine
 */
public class A003243 extends A003240 {

  private int mN = 0;

  @Override
  public Z next() {
    final Z theta = super.next();
    if (++mN <= 1) {
      return Z.ONE;
    }
    return theta.subtract(mSquare.coeff(mN).add(mPi2.coeff(mN)).divide2()).add(mT2.coeff(mN));
  }
}
