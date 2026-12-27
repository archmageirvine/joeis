package irvine.oeis.a078;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A078991 Coefficients of the polynomials in the numerator of the generating function x/(1-x-x^2) for the Fibonacci sequence and its successive derivatives starting with the highest power of x.
 * @author Sean A. Irvine
 */
public class A078991 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> D = Polynomial.create(1, -1, -1);
  private Polynomial<Z> mNum = Polynomial.create(0, 1);
  private int mOrder = 0;
  private int mK = 2;

  @Override
  public Z next() {
    if (--mK < 0) {
      // Differentiate N/D^k and retain the sign convention of the triangle.
      final Polynomial<Z> t = RING.multiply(RING.multiply(mNum, RING.diff(D)), Z.valueOf(++mOrder));
      mNum = RING.subtract(t, RING.multiply(D, RING.diff(mNum)));
      if (mOrder == 1) {
        mNum = RING.negate(mNum);
      }
      mK = mNum.degree();
    }
    return mNum.coeff(mK);
  }
}
