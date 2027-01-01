package irvine.oeis.a109;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A109272 Floor of expansion (1+e*x)^Pi.
 * @author Gregory Morse
 */
public class A109272 extends Sequence1 {

  private long mN = -1;
  private CR mCoeff = CR.ONE;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    mCoeff = mCoeff.multiply(CR.E).multiply(CR.PI.subtract(mN - 1)).divide(mN);
    return mCoeff.floor();
  }
}
