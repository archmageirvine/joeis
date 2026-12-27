package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A241186 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= n) = numerator of Integral_{x=0..n} binomial(x,k).
 * @author Gregory Morse
 */
public class A241186 extends Triangle {

  protected static Q integral(final int n, final int k) {
    Q sum = Q.ZERO;
    for (int j = 0; j <= k; ++j) {
      sum = sum.add(new Q(Functions.STIRLING1.z(k, j).multiply(Z.valueOf(n).pow(j + 1)), j + 1));
    }
    return sum.divide(Functions.FACTORIAL.z(k));
  }

  @Override
  protected Z compute(final int n, final int k) {
    return integral(n, k).num();
  }
}
