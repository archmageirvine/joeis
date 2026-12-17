package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A403184 Least prime factor of (5^n - 2^n)/3.
 * @author Sean A. Irvine
 */
public class A403184 extends Sequence2 {

  private long mN = 1;

  @Override
  public Z next() {
    return Functions.LPF.z(Z.FIVE.pow(++mN).subtract(Z.TWO.pow(mN)).divide(3));
  }
}
