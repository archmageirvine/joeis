package irvine.oeis.a154;

import irvine.math.z.Z;

/**
 * A154854 Triangle of coefficients of p(x,n) = (1/2)*(1-x)^(n+1)*Sum_{m &gt;= 0} ((4*m+3)^n - (4*m+1)^n)*x^m, read by rows.
 * @author Gregory Morse
 */
public class A154854 extends A154646 {

  @Override
  protected Z compute(final int n, final int k) {
    return coefficient(n, k, 4, 3).subtract(coefficient(n, k, 4, 1)).divide(2);
  }
}
