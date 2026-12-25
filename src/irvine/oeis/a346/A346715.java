package irvine.oeis.a346;

import irvine.math.polynomial.EulerPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A346715 The denominators of the semiderivative of the Euler polynomials at x = 1 and normalized by sqrt(Pi).
 * @author Gregory Morse
 */
public class A346715 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    final Polynomial<Q> row = EulerPolynomials.eulerPolynomial(++mN);
    Q sum = Q.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(row.coeff(k).multiply(Z.ONE.shiftLeft(2L * k)).divide(Binomial.binomial(2L * k, k)));
    }
    return sum.den();
  }
}
