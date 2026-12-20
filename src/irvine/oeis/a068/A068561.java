package irvine.oeis.a068;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A068561 Numerators of coefficients in (1+x)^(1/3)-(1-x)^(1/3) power series.
 * @author Sean A. Irvine
 */
public class A068561 extends Sequence1 {

  private long mN = -1;

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z next() {
    mN += 2;
    return select(Binomial.binomial(Q.ONE_THIRD, mN).multiply(2));
  }
}
