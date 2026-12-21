package irvine.oeis.a154;

import irvine.math.z.Z;

/**
 * A154647 Triangle, T(n, k) = [x^k]( p(x, n) ), where (1/2)*(1-x)^(n+1) * Sum_{j &gt;= 0} ((4*j + 3)^n + (4*j+1)^n )*x^j, read by rows.
 * @author Gregory Morse
 */
public class A154647 extends A154646 {

  @Override
  protected Z compute(final int n, final int k) {
    return coefficient(n, k, 4, 3).add(coefficient(n, k, 4, 1)).divide(2);
  }
}
