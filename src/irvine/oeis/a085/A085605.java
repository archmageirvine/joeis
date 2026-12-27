package irvine.oeis.a085;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.polynomial.PolynomialNorm;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A085605 Resultant of the polynomial x^n-1 and the Chebyshev polynomial of the second kind U_n(x).
 * @author Sean A. Irvine
 */
public class A085605 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final ChebyshevPolynomials mC = new ChebyshevPolynomials(2);
  private int mN = 0;

  @Override
  public Z next() {
    return PolynomialNorm.norm(RING.negate(RING.oneMinusXToTheN(++mN)), mC.getValue(mN)).abs();
  }
}
