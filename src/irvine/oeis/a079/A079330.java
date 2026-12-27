package irvine.oeis.a079;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A079330 Numerators of coefficients of odd powers of 1/q in the solution series for tan(x)/x=1.
 * @author Gregory Morse
 */
public class A079330 extends Sequence1 {

  private final List<Z> mX = new ArrayList<>();
  private final List<Z> mR = new ArrayList<>();

  protected Q nextCoefficient() {
    // Invert x + cot(x) = 1/t. Then x' = R^2 with R = 1 + t*x*R.
    // Store just the odd e.g.f. coefficients of x and even ones of R.
    final int n = mX.size();
    Z r = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      r = r.add(Binomial.binomial(2L * n - 1, 2L * k + 1).multiply(mX.get(k)).multiply(mR.get(n - k - 1)));
    }
    mR.add(n == 0 ? Z.ONE : r.multiply(2L * n));
    Z x = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      x = x.add(Binomial.binomial(2L * n, 2L * k).multiply(mR.get(k)).multiply(mR.get(n - k)));
    }
    mX.add(x);
    return new Q(x, Functions.FACTORIAL.z(2L * n + 1));
  }

  @Override
  public Z next() {
    return nextCoefficient().num();
  }
}
