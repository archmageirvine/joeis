package irvine.oeis.a154;

import irvine.math.z.Z;

/**
 * A154855 Triangle of coefficients of p(x,n) = (1/3)*(1-x)^(n+1)*Sum_{m &gt;= 0} ((5*m+4)^n - (5*m+1)^n)*x^m, read by rows.
 * @author Gregory Morse
 */
public class A154855 extends A154646 {

  @Override
  protected Z compute(final int n, final int k) {
    return coefficient(n, k, 5, 4).subtract(coefficient(n, k, 5, 1)).divide(3);
  }
}
