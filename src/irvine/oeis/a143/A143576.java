package irvine.oeis.a143;

import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A143576 Triangle V(n,k) read by rows: V(0,0)=1, V(n,k) = [x^k] (T(n-1) + x*U(n-1)) where T(n) and U(n) are the n-th Chebyshev polynomials of the first and second forms, respectively.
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
