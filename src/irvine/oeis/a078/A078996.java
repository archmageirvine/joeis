package irvine.oeis.a078;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A078996 Triangle read by rows: let f(x) = x/(1-x-x^2); n-th row gives coefficients of denominator polynomial of n-th derivative f(x)^(n), with highest powers first, for n &gt;= 0.
 * @author Sean A. Irvine
 */
public class A078996 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> D = Polynomial.create(1, -1, -1);
  private Polynomial<Z> mDen = D;
  private int mK = 3;

  @Override
  public Z next() {
    if (--mK < 0) {
      // The poles are simple, so each derivative raises both orders by one.
      // After the initial row the denominator is normalized to be monic.
      mDen = RING.multiply(mDen, mDen.degree() == 2 ? D : RING.negate(D));
      mK = mDen.degree();
    }
    return mDen.coeff(mK);
  }
}
