package irvine.oeis;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coefficients of a finite product of factors <code>1+x^k</code>
 * with exponents in arithmetic progression.
 * @author Gregory Morse
 */
public class FiniteBinomialProduct extends FiniteSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private static Polynomial<Z> product(final int start, final int step, final int count, final int extra) {
    Polynomial<Z> p = RING.one();
    for (int i = 0; i < count; ++i) {
      p = RING.multiply(p, RING.onePlusXToTheN(start + step * i));
    }
    return extra == 0 ? p : RING.multiply(p, RING.onePlusXToTheN(extra));
  }

  /**
   * Construct the coefficient sequence.
   * @param start first exponent
   * @param step increment between exponents
   * @param count number of exponents in the progression
   * @param extra exponent of one additional factor, or zero for none
   */
  public FiniteBinomialProduct(final int start, final int step, final int count, final int extra) {
    super(product(start, step, count, extra));
  }
}
