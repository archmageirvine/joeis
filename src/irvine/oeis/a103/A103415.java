package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A103415 Triangle, read by rows, T(n,k) = A000129(n+1) - Sum_{j=1..k} t(n+1, j), where t(n, k) is defined in the formula section.
 * @author Gregory Morse
 */
public class A103415 extends Triangle {

  @Override
  public Z compute(final int n, final int k) {
    Z result = Functions.PELL.z(n + 1);
    for (int j = 0; j < k; ++j) {
      for (int i = 0; i <= Math.min(j, n - j); ++i) {
        result = result.subtract(Binomial.binomial(j, i).multiply(Binomial.binomial(n - i, j)));
      }
    }
    return result;
  }
}
