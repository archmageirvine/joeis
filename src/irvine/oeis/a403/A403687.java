package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A403687 Least prime factor of (6^n - 1)/5.
 * @author Sean A. Irvine
 */
public class A403687 extends Sequence2 {

  private long mN = 1;

  @Override
  public Z next() {
    return Functions.LPF.z(Z.SIX.pow(++mN).subtract(1).divide(5));
  }
}
