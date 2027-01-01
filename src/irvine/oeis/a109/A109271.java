package irvine.oeis.a109;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A109271 Floor of expansion (1+Pi*x)^e.
 * @author Gregory Morse
 */
public class A109271 extends Sequence1 {

  private long mN = -1;
  private CR mCoeff = CR.ONE;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    mCoeff = mCoeff.multiply(CR.PI).multiply(CR.E.subtract(mN - 1)).divide(mN);
    return mCoeff.floor();
  }
}
