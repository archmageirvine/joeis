package irvine.oeis.a087;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087851 a(n) = abs(a(n-1) - floor(n*phi)), where phi=(1+sqrt(5))/2, with a(1) = a(2) = 1.
 * @author Sean A. Irvine
 */
public class A087851 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    if (++mN > 2) {
      mA = mA.subtract(CR.PHI.multiply(mN).floor()).abs();
    }
    return mA;
  }
}
