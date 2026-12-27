package irvine.oeis.gf;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * E.g.f. sum of products of exp(b^k*x)-1, with each product divided by its number of factors factorial.
 * @author Gregory Morse
 */
public class GeometricExponentialProducts extends LambdaSequence {
  /**
   * Construct the sequence.
   * @param base geometric ratio
   */
  protected GeometricExponentialProducts(final int base) {
    super(0, n -> coefficient(base, Math.toIntExact(n)));
  }

  private static Z coefficient(final int base, final int n) {
    if (n == 0) {
      return Z.ONE;
    }
    final Z denominator = Functions.FACTORIAL.z(n);
    Z[] product = new Z[n + 1];
    Arrays.fill(product, Z.ZERO);
    product[0] = Z.ONE;
    Z weight = Z.ONE;
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      final Z[] next = new Z[n + 1];
      Arrays.fill(next, Z.ZERO);
      for (int m = j; m <= n; ++m) {
        Z power = Z.ONE;
        for (int k = 1; k <= m - j + 1; ++k) {
          power = power.multiply(weight);
          next[m] = next[m].add(Binomial.binomial(m, k).multiply(power).multiply(product[m - k]));
        }
      }
      sum = sum.add(next[n].multiply(denominator.divide(Functions.FACTORIAL.z(j))));
      product = next;
      weight = weight.multiply(base);
    }
    return sum.divide(denominator);
  }
}
