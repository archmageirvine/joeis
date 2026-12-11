package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A087727 Triangle read by rows: T(n,k) = (2 * (binomial(n,k)) * (n + 2 * k + 3)!)/((k + 1)! * (k + 2)! * (n + 3)!).
 * @author Sean A. Irvine
 */
public class A087727 extends Sequence0 {

  private long mN = 0;
  private long mM = -1;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return Binomial.binomial(mN, mM)
      .multiply(Functions.FACTORIAL.z(mN + 2 * mM + 3).divide(Functions.FACTORIAL.z(mN + 3)))
      .multiply2()
      .divide(Functions.FACTORIAL.z(mM + 2))
      .divide(Functions.FACTORIAL.z(mM + 1));
  }
}
