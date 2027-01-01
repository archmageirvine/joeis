package irvine.oeis.a404;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A404052 allocated for Shaun Cooper.
 * @author Sean A. Irvine
 */
public class A404052 extends Sequence0 {

  private long mN = -1;
  private Z mA = Z.ONE;
  private Z mB = Z.FIVE;
  private Z mC = Z.valueOf(33);

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    } else if (mN == 1) {
      return Z.FIVE;
    } else if (mN > 2) {
      final long m = mN - 1;
      final Z t = mC.multiply(2 * m + 1).multiply(11 * m * m + 11 * m + 5)
        .subtract(mB.multiply(m).multiply(121 * m * m + 20))
        .add(mA.multiply(98 * m).multiply(m - 1).multiply(2 * m - 1))
        .divide(Z.valueOf(mN).pow(3));
      mA = mB;
      mB = mC;
      mC = t;
    }
    return mC;
  }
}
