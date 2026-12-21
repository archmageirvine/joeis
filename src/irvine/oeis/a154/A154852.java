package irvine.oeis.a154;

import irvine.math.z.Z;

/**
 * A154852 Triangle of coefficients of p(x,n) = (1/4)*(1-x)^(n+1)*Sum_{m &gt;= 0} ((2*m- 1)^n - (2*m+3)^n)*x^m, read by rows.
 * @author Gregory Morse
 */
public class A154852 extends A154646 {

  @Override
  protected Z compute(final int n, final int k) {
    return coefficient(n, k, 2, -1).subtract(coefficient(n, k, 2, 3)).divide(4);
  }
}
