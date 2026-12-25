package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.polynomial.LaguerrePolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A123202 Triangle of coefficients of n!*(1 - x)^n*L_n(x/(1 - x)), where L_n(x) is the Laguerre polynomial.
 * @author Gregory Morse
 */
public class A123202 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    final Polynomial<Q> row = LaguerrePolynomials.p(0, n);
    Q total = Q.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Q term = row.coeff(j).multiply(Binomial.binomial(n - j, k - j));
      total = ((k - j) & 1) == 0 ? total.add(term) : total.subtract(term);
    }
    return total.multiply(Functions.FACTORIAL.z(n)).toZ();
  }
}
