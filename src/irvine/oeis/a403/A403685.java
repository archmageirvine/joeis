package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403685 Number of divisors of (6^n - 1)/5.
 * @author Sean A. Irvine
 */
public class A403685 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Functions.SIGMA0.z(Z.SIX.pow(++mN).subtract(1).divide(5));
  }
}
