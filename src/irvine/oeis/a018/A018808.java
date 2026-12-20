package irvine.oeis.a018;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A018808 Number of lines through at least 2 points of an n X n grid of points.
 * @author Sean A. Irvine
 */
public class A018808 extends Sequence0 {

  private Z mL = Z.ZERO;
  private Z mR = Z.ZERO;
  private Z mA = Z.ZERO;
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN > 1) {
      final long k = mN - 1;
      final Z phi = Functions.PHI.z(k);
      final Z r = (k & 1) == 1 ? phi.multiply(k) : (k & 3) == 0 ? phi.multiply(k / 2) : Z.ZERO;
      mL = mA.multiply2().subtract(mL).add(r);
      mR = mR.add(((k & 1) == 1 ? phi : phi.subtract(Functions.PHI.z(k / 2))).multiply(4));
      mA = mL.multiply2().subtract(mA).add(mR);
    }
    return mA;
  }
}
