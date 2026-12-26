package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403594 allocated for Joshua Vhitmer.
 * @author Sean A. Irvine
 */
public class A403594 extends Sequence0 {

  private long mN = -1;
  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;

  @Override
  public Z next() {
    if (++mN > 0) {
      final Z t = mB.multiply(3 * mN * mN + 5 * mN + 1).subtract(mA.multiply(2 * mN - 1).multiply(mN + 2).multiply(mN * mN));
      mA = mB;
      mB = t;
    }
    return mB;
  }
}
