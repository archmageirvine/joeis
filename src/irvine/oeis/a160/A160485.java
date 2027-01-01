package irvine.oeis.a160;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A160485 Triangle of the RBS1 polynomial coefficients.
 * @author Gregory Morse
 */
public class A160485 extends Triangle {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> A = Polynomial.create(1, -4, 4);
  private static final Polynomial<Z> B = Polynomial.create(0, -2, 4);
  private Polynomial<Z> mP = RING.one();

  /** Construct the sequence. */
  public A160485() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0 && n > 0) {
      mP = RING.subtract(RING.multiply(A, mP), RING.multiply(B, RING.substitute(mP, RING.onePlusXToTheN(1))));
    }
    return mP.coeff(k);
  }
}
