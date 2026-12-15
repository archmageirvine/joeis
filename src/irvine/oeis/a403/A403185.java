package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A403185 allocated for Clark Kimberling.
 * @author Sean A. Irvine
 */
public class A403185 extends Sequence2 {

  private long mN = 1;

  @Override
  public Z next() {
    return Functions.GPF.z(Z.FIVE.pow(++mN).subtract(Z.TWO.pow(mN)).divide(3));
  }
}
