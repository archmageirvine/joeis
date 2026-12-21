package irvine.oeis.a384;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A384356 Expansion of Product_{k&gt;=1} 1/(1 - k*(k+1)/2 * x)^((1/18) * (2/3)^k).
 * @author Gregory Morse
 */
public class A384356 extends LogDerivativeTransform {

  /**
   * Construct the product from geometrically weighted moments.
   * @param degree degree of the polynomial
   * @param q geometric ratio is q/(q+1)
   * @param divisor normalization of the moments
   * @param binomial use binomial(k, degree) instead of k^degree
   */
  protected A384356(final int degree, final int q, final int divisor, final boolean binomial) {
    super(new LambdaSequence(1, n -> {
      // For a polynomial P, sum P(k)*(q/(q+1))^k = (q+1)*sum q^j*Delta^j P(0).
      final int size = Math.toIntExact(degree * n);
      final Z[] row = new Z[size + 1];
      for (int k = 0; k <= size; ++k) {
        row[k] = binomial ? Binomial.binomial(k, degree).pow(n) : Z.valueOf(k).pow(size);
      }
      Z sum = Z.ZERO;
      Z weight = Z.ONE;
      for (int j = 0; j <= size; ++j) {
        sum = sum.add(row[0].multiply(weight));
        weight = weight.multiply(q);
        for (int k = 0; k < size - j; ++k) {
          row[k] = row[k + 1].subtract(row[k]);
        }
      }
      return sum.divide(divisor);
    }));
  }

  /** Construct the sequence. */
  public A384356() {
    this(2, 2, 4, true);
  }
}
