package irvine.oeis.a337;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A337841 Triangle read by rows, T(n, k) = binomial(2*n-1, 2*k-1) * binomial(2*n-2*k, n-k) * (k+1) / binomial(n+k+1, n-k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A337841 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.ZERO.pow(n);
    }
    if (k == n) {
      return Z.valueOf(n).add(1);
    }
    return new Q(get(n - 1, k).multiply(Z.valueOf(2).multiply(n).subtract(2)).multiply(Z.valueOf(2).multiply(n).subtract(1)), Z.valueOf(n).subtract(1).multiply(Z.valueOf(n).add(2)).subtract(Z.valueOf(k).subtract(1).multiply(Z.valueOf(k).add(2)))).toZ();
  }
}
