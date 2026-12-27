package irvine.oeis.a178;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A178779 Expansion of the polynomial x^12*(x^6-1)*(x^4-1)*(x^3-1)*(x-1) in increasing powers of x.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178779 extends FiniteSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private static Polynomial<Z> product(final int shift, final int[] powers) {
    Polynomial<Z> p = RING.monomial(Z.ONE, shift);
    for (final int k : powers) {
      p = RING.multiply(p, k < 0 ? RING.onePlusXToTheN(-k) : RING.negate(RING.oneMinusXToTheN(k)));
    }
    return p;
  }

  /**
   * Construct the coefficient sequence.
   * @param shift initial power of x
   * @param powers factors x^k - 1, with -k denoting x^k + 1
   */
  protected A178779(final int shift, final int... powers) {
    super(0, FINITE, product(shift, powers));
  }

  /** Construct the sequence. */
  public A178779() {
    this(12, 6, 4, 3, 1);
  }
}
