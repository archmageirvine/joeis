package irvine.oeis.gf;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * Alternating product of geometric factors 1 - m*x^k, reciprocated for odd k.
 * @author Gregory Morse
 */
public class AlternatingGeometricProduct extends LogDerivativeTransform {

  /**
   * Construct the series.
   * @param base the multiplier m
   */
  protected AlternatingGeometricProduct(final int base) {
    super(new LambdaSequence(1, n -> coefficient(n, base)));
  }

  private static Z coefficient(final long n, final int base) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final Z term = d.multiply(Z.valueOf(base).pow(n / d.longValueExact()));
      sum = d.isEven() ? sum.subtract(term) : sum.add(term);
    }
    return sum;
  }
}
