package irvine.oeis.a154;

import irvine.math.z.Z;

/**
 * A154853 Triangle of coefficients of p(x,n) = (1-x)^(n+1)*Sum_{m &gt;= 0} ((3*m+2)^n - (3*m+1)^n)*x^m, read by rows.
 * @author Gregory Morse
 */
public class A154853 extends A154646 {

  @Override
  protected Z compute(final int n, final int k) {
    return coefficient(n, k, 3, 2).subtract(coefficient(n, k, 3, 1));
  }
}
