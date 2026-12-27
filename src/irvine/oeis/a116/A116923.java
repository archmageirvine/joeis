package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A116923 Triangle T(n,k) = Sum_{i=0..k} (-1)^(i+k)*binomial(k,i)*Sum_{j=0..n} (i+1)^j*(3n-3j+1) read by rows.
 * @author Gregory Morse
 */
public class A116923 extends Triangle {

  @Override
  public Z compute(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      sum = sum.add(Functions.STIRLING2.z(j + 1, k + 1).multiply(3L * (n - j) + 1));
    }
    return sum.multiply(Functions.FACTORIAL.z(k));
  }
}
