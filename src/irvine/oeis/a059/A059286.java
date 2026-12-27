package irvine.oeis.a059;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A059286 Triangle T(n,k) (0 &lt;= k &lt;= n) with e.g.f. exp(x*y/(1-y)).
 * @author Sean A. Irvine
 */
public class A059286 extends Sequence0 {

  private int mN = -1;
  private int mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    if (mM == 0) {
      return mN == 0 ? Z.ONE : Z.ZERO;
    }
    return Binomial.binomial(mM - 1, mN - mM - 1).multiply(Functions.FACTORIAL.z(mM));
  }
}
