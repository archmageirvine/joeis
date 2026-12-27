package irvine.oeis.a065;

import irvine.math.MemoryFunctionInt2;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A065551 Triangle of Faulhaber numbers (numerators) read by rows.
 * @author Sean A. Irvine
 */
public class A065551 extends Sequence0 {

  private int mN = -1;
  private int mM = 0;

  // Multiply the e.g.f. by sinh(x/2) and compare the coefficient of
  // x^(2n+2) t^(k+1) in cosh(x*sqrt(1/4+t)) - cosh(x/2).
  private final MemoryFunctionInt2<Q> mCoeff = new MemoryFunctionInt2<>() {
    @Override
    protected Q compute(final int n, final int k) {
      Q t = new Q(Binomial.binomial(n + 1, k + 1), Z.ONE.shiftLeft(2L * (n - k)));
      for (int j = k; j < n; ++j) {
        final Q c = new Q(Binomial.binomial(2L * n + 2, 2L * j + 1), Z.ONE.shiftLeft(2L * (n - j) + 1));
        t = t.subtract(c.multiply(get(j, k)));
      }
      return t.divide(n + 1);
    }
  };

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return select(mCoeff.get(mN, mM));
  }
}
