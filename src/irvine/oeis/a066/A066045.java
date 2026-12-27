package irvine.oeis.a066;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A066045 Triangle T(n,k) defined by Sum_{1&lt;=k&lt;=n} T(n,k)*u^k*t^n/n! = exp(((1-t)*(1-t^2)*(1-t^3)...)^(-u)-1).
 * @author Sean A. Irvine
 */
public class A066045 extends Sequence1 {

  private int mN = 0;
  private int mM = 0;

  // If L = Sum sigma(j)*t^j/j, the u^k coefficient is Bell(k)*L^k/k!.
  private final MemoryFunctionInt2<Z> mCoeff = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int j = 1; j <= n - k + 1; ++j) {
        final Z weight = Functions.FACTORIAL.z(j - 1).multiply(Functions.SIGMA1.z(j));
        sum = sum.add(weight.multiply(Binomial.binomial(n - 1, j - 1)).multiply(get(n - j, k - 1)));
      }
      return sum;
    }
  };

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    return Functions.BELL.z(mM).multiply(mCoeff.get(mN, mM));
  }
}
