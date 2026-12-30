package irvine.oeis.a054;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A054798 Let N(k) and D(k) be the sequences defined in A054765 and A012244; write N(k)* D(k+j ) - N(k+j)*D(k) = (-1)^(k+1)*(k!)^2*P(k) where P(k) is a polynomial in k of degree j-1; sequence gives coefficients of expansion of P(k) in powers of k for j=1,2,3,...
 * @author Gregory Morse
 */
public class A054798 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mPrev = RING.zero();
  private Polynomial<Z> mCurrent = RING.one();
  private int mJ = 1;
  private int mK = 0;

  @Override
  public Z next() {
    if (mK < 0) {
      // The determinant inherits the common recurrence of A054765 and A012244.
      final Polynomial<Z> t = RING.add(RING.x(), RING.monomial(Z.valueOf(mJ), 0));
      final Polynomial<Z> linear = RING.add(RING.multiply(t, Z.TWO), RING.one());
      final Polynomial<Z> next = RING.add(RING.multiply(linear, mCurrent), RING.multiply(RING.multiply(t, t), mPrev));
      mPrev = mCurrent;
      mCurrent = next;
      mK = mJ++;
    }
    return mCurrent.coeff(mK--);
  }
}
