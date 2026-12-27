package irvine.oeis.a060;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.gf.PolynomialBellReversion;

/**
 * A060694 A triangle related to rooted trees.
 * @author Gregory Morse
 */
public class A060694 extends PolynomialBellReversion {

  /** Construct the sequence. */
  public A060694() {
    super(1);
  }

  @Override
  protected Polynomial<Z> weight(final int k, final Polynomial<Z> previous) {
    // Set t=1/2, x=2/(1+u), y=-(1+u)z and Z=-(1+u)P in the implicit equation.
    // Then z = 2(1-exp(-(1+u)P))/(1+u) - (1-exp(-uP))/u.
    final Polynomial<Z> p = RING.subtract(RING.multiply(RING.pow(Polynomial.create(1, 1), k - 1), Z.TWO), RING.one().shift(k - 1));
    return (k & 1) == 0 ? p : RING.negate(p);
  }
}
