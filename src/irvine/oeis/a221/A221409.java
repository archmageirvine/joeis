package irvine.oeis.a221;

import java.util.ArrayList;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A221409 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n-1)^n * x^n * A(n*x)^n/n! * exp(-(n-1)*x*A(n*x)).
 * @author Gregory Morse
 */
public class A221409 extends Sequence0 {

  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final MemoryFunctionInt2<Z> mPowers = new MemoryFunctionInt2<Z>() {
    @Override
    protected Z compute(final int power, final int degree) {
      if (degree == 0) {
        return Z.ONE;
      }
      if (power == 0) {
        return Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int j = 0; j <= degree; ++j) {
        sum = sum.add(mTerms.get(j).multiply(get(power - 1, degree - j)));
      }
      return sum;
    }
  };

  @Override
  public Z next() {
    final int n = mTerms.size();
    // The k=0 term is exp(x); the k=1 term vanishes.
    Q sum = new Q(Z.ONE, Functions.FACTORIAL.z(n));
    for (int k = 2; k <= n; ++k) {
      final Z base = Z.valueOf(k - 1);
      final Z kf = Functions.FACTORIAL.z(k);
      for (int j = 0; j <= n - k; ++j) {
        final int d = n - k - j;
        final Z coeff = mPowers.get(k + j, d).multiply(Z.valueOf(k).pow(d)).multiply(base.pow(k + j));
        sum = sum.add(new Q((j & 1) == 0 ? coeff : coeff.negate(), kf.multiply(Functions.FACTORIAL.z(j))));
      }
    }
    if (!sum.den().equals(Z.ONE)) {
      throw new ArithmeticException("Nonintegral coefficient");
    }
    mTerms.add(sum.num());
    return sum.num();
  }
}
