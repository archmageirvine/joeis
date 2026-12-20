package irvine.oeis.a078;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A078297 Triangle of numerators of Integral_{x=0..1} LegendreP(m,x) * LegendreP(n,x) dx.
 * @author Sean A. Irvine
 */
public class A078297 extends Sequence0 {

  private int mN = 0;
  private int mM = -1;

  protected Z select(final Q n) {
    return n.num();
  }

  private Q atZero(final int n) {
    final Z c = Binomial.binomial(n, n / 2);
    return new Q((n & 2) == 0 ? c : c.negate(), Z.ONE.shiftLeft(n));
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    if (mN == mM) {
      return select(new Q(1, 2L * mN + 1));
    }
    if (((mN ^ mM) & 1) == 0) {
      return select(Q.ZERO);
    }
    // Integrate the Legendre equations by parts; P'_j(0) = j P_{j-1}(0).
    final int odd = (mN & 1) == 0 ? mM : mN;
    final int even = mN + mM - odd;
    return select(atZero(even).multiply(atZero(odd - 1)).multiply(odd).divide((odd - even) * (odd + (long) even + 1)));
  }
}
