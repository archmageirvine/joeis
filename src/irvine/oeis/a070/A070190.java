package irvine.oeis.a070;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A070190 Expansion of e.g.f. I_0(2*x)^5 + 2*Sum_{k&gt;=1} I_k(2*x)^5, where I_n(z) are modified Bessel functions of order n.
 * @author Sean A. Irvine
 */
public class A070190 extends Sequence0 {

  private int mN = -1;

  // n! [x^n] I_k(2*x)^r. The coefficients of a single factor are binomial.
  private final MemoryFunctionInt3<Z> mBessel = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int r) {
      if (r == 1) {
        return Binomial.binomial(n, (n - k) / 2);
      }
      Z sum = Z.ZERO;
      for (int j = k; j <= n - (r - 1) * k; j += 2) {
        sum = sum.add(Binomial.binomial(n, j).multiply(get(j, k, 1)).multiply(get(n - j, k, r - 1)));
      }
      return sum;
    }
  };

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = mN & 1; 5 * k <= mN; k += 2) {
      sum = sum.add(mBessel.get(mN, k, 5).multiply(k == 0 ? 1 : 2));
    }
    return sum;
  }
}
