package irvine.oeis.a383;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A383235 Triangle read by rows: T(n,k) = 2*floor(k/2)*T(n-1,k) + T(n-1,k-1), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A383235 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return new Q(k, 2).floor().multiply(2).multiply(get(n - 1, k)).add(get(n - 1, k - 1));
  }
}
