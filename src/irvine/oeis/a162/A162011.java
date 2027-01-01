package irvine.oeis.a162;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A162011 A sequence related to the recurrence relations of the right hand columns of the EG1 triangle A162005.
 * @author Gregory Morse
 */
public class A162011 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mFactor = RING.one();
  private Polynomial<Z> mP = RING.one();
  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mP.degree()) {
      mK = 0;
      final long b = 2L * ++mN - 1;
      mFactor = RING.multiply(mFactor, Polynomial.create(1, -b * b));
      mP = RING.multiply(mP, mFactor);
    }
    return mP.coeff(mK);
  }
}
