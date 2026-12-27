package irvine.oeis.a072;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A072350 E.g.f. A(x) satisfies A(A(x)) = tan(x), where A(x) = Sum_{n&gt;=1} a(n)*x^(2n-1)/(2n-1)!.
 * @author Sean A. Irvine
 */
public class A072350 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();
  private int mN = -1;

  // Partial exponential Bell polynomials: n! [x^n] A(x)^k / k!.
  private final MemoryFunctionInt2<Z> mBell = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 1) {
        return mA.get(n / 2);
      }
      Z sum = Z.ZERO;
      for (int j = 1; j <= n - k + 1; j += 2) {
        sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(mA.get(j / 2)).multiply(get(n - j, k - 1)));
      }
      return sum;
    }
  };

  @Override
  public Z next() {
    mN += 2;
    Z t = RationalSeriesEnum.TAN.s().coeff(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
    if (mN > 1) {
      for (int k = 3; k < mN; k += 2) {
        t = t.subtract(mA.get(k / 2).multiply(mBell.get(mN, k)));
      }
      // The new coefficient occurs in both the inner and outer series.
      t = t.divide2();
    }
    mA.add(t);
    return t;
  }
}
