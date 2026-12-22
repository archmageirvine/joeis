package irvine.oeis.transform;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Numerators or denominators of the Dirichlet coefficients of a rational power of zeta.
 * @author Gregory Morse
 */
public class DirichletZetaPower extends LambdaSequence {

  private static Q coefficient(final long n, final Q exponent, final int shift) {
    final FactorSequence fs = Jaguar.factor(n);
    Q product = new Q(Z.valueOf(n).pow(shift));
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      Q factor = Q.ONE;
      for (int j = 0; j < e; ++j) {
        factor = factor.multiply(exponent.add(j)).divide(j + 1);
      }
      product = product.multiply(factor);
    }
    return product;
  }

  /**
   * Construct the sequence from the coefficients of zeta(s - shift)^(numerator/denominator).
   * @param numerator exponent numerator
   * @param denominator exponent denominator
   * @param shift shift of s in the zeta function argument
   * @param den whether to return denominators instead of numerators
   */
  public DirichletZetaPower(final int numerator, final int denominator, final int shift, final boolean den) {
    this(new Q(numerator, denominator), shift, den);
  }

  private DirichletZetaPower(final Q exponent, final int shift, final boolean den) {
    super(1, n -> {
      final Q c = coefficient(n, exponent, shift);
      return den ? c.den() : c.num();
    });
  }
}
