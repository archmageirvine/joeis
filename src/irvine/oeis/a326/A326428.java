package irvine.oeis.a326;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A326428 E.g.f.: Sum_{n&gt;=0} (exp(n*x) + 1)^n * exp(-x*exp(n*x)) * x^n / n!.
 * @author Gregory Morse
 */
public class A326428 extends Sequence0 {

  private int mN = -1;

  // Group by total explicit degree r, then choose k exponential factors.
  // Expanding (r-j)^t in falling factorials collapses the alternating
  // binomial sum over j, leaving binomial(r,l) times the following weight.
  private final MemoryFunctionInt2<Z> mWeights = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int t, final int l) {
      Z sum = Z.ZERO;
      for (int k = 0; k <= l; ++k) {
        sum = sum.add(Binomial.binomial(l, k).multiply(Z.valueOf(k).pow(t)));
      }
      return sum.multiply(Functions.FACTORIAL.z(l)).multiply(Functions.STIRLING2.z(t, l));
    }
  };

  protected Z weight(final int t, final int l) {
    return mWeights.get(t, l);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int t = 0; t <= mN; ++t) {
      final int r = mN - t;
      Z inner = Z.ZERO;
      for (int l = 0; l <= Math.min(r, t); ++l) {
        inner = inner.add(Binomial.binomial(r, l).multiply(weight(t, l)));
      }
      sum = sum.add(Binomial.binomial(mN, t).multiply(inner));
    }
    return sum;
  }
}
