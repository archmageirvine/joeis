package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403182 allocated for Clark Kimberling.
 * @author Sean A. Irvine
 */
public class A403182 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Functions.SIGMA0.z(Z.FIVE.pow(++mN).subtract(Z.TWO.pow(mN)).divide(3));
  }
}
