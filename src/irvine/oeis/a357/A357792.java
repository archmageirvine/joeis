package irvine.oeis.a357;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.CatalanThetaCoefficients;
import java.util.ArrayList;
import java.util.List;

/**
 * A357792 a(n) = coefficient of x^n in A(x) = Sum_{n&gt;=0} C(x)^n * (1 - C(x)^n)^n, where C(x) = x + C(x)^2 is a g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A357792 extends Sequence0 {

  private final List<Z> mWeights = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mWeights.size();
    if (n == 0) {
      mWeights.add(Z.ONE);
      return Z.ONE;
    }
    Z weight = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValueExact();
      final int j = n / k - 1;
      final Z c = Binomial.binomial(k, j);
      weight = (j & 1) == 0 ? weight.add(c) : weight.subtract(c);
    }
    mWeights.add(weight);
    Z total = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final Z w = mWeights.get(k);
      if (!w.isZero()) {
        total = total.add(w.multiply(CatalanThetaCoefficients.power(n - k, k)));
      }
    }
    return total;
  }
}
