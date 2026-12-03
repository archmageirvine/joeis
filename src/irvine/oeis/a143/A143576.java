package irvine.oeis.a143;

import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A143576 A triangle of coefficients formed by adding Chebyshev T(x,n) to x*U(x,n): p(x,n)=ChebyshevT[n, x] + x*ChebyshevU[n, x].
 * @author Sean A. Irvine
 */
public class A143576 extends Sequence1 {

  private final ChebyshevPolynomials mT = new ChebyshevPolynomials(1);
  private final ChebyshevPolynomials mU = new ChebyshevPolynomials(2);
  private int mN = 0;
  private int mM = -1;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    if (mN == 0) {
      return Z.ONE;
    }
    return mT.getValue(mN - 1).coeff(mM).add(mN == 0 ? Z.ZERO : mU.getValue(mN - 1).coeff(mM - 1));
  }
}
