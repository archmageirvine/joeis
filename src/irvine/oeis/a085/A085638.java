package irvine.oeis.a085;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.HermitePolynomials;
import irvine.math.polynomial.PolynomialNorm;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A085638 Resultant of the polynomial x^n-1 and the Hermite polynomial H_n(x).
 * @author Sean A. Irvine
 */
public class A085638 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final HermitePolynomials mH = new HermitePolynomials();
  private int mN = 0;

  @Override
  public Z next() {
    return PolynomialNorm.norm(RING.negate(RING.oneMinusXToTheN(++mN)), mH.getValue(mN));
  }
}
