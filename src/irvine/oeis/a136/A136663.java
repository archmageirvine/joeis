package irvine.oeis.a136;

import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A136663 Triangle read by rows: T(n, k) is the coefficient of x^k in Q_n(x) = Sum_{m=0..n} binomial(n, m)*T_m(x) for n &gt;= 0 and 0 &lt;= k &lt;= n, where T_m(x) are the Chebyshev polynomials of the first kind (A053120).
 * @author Gregory Morse
 */
public class A136663 extends BaseTriangle {
  private final ChebyshevPolynomials mPolynomials = new ChebyshevPolynomials(1);

  /** Construct the sequence. */
  public A136663() {
    super(1, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    Z total = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      total = total.add(Binomial.binomial(n, j).multiply(mPolynomials.getValue(j).coeff(k)));
    }
    return total;
  }
}
