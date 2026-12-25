package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A346083 Triangle, read by rows, defined by recurrence: T(n,k) = T(n-1,k-1) + (-1)^k * (2 * k + 1) * T(n-1,k) for 0 &lt; k &lt; n with initial values T(n,0) = T(n,n) = 1 for n &gt;= 0 and T(i,j) = 0 if j &lt; 0 or j &gt; i.
 * @author Gregory Morse
 */
public class A346083 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(1);
    }
    if (k == n) {
      return Z.valueOf(1);
    }
    return get(n - 1, k - 1).add(Z.NEG_ONE.pow(k).multiply(Z.TWO.multiply(k).add(1)).multiply(get(n - 1, k)));
  }
}
