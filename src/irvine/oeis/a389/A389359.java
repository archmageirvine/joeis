package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A389359 Triangle read by rows: T(n,0) = 1, T(n,n) = n+1 and T(n,k) = T(n, k-1) + T(n-1, k-1) + T(n-2, k-1) +1 for 0 &lt; k &lt; n.
 * @author Gregory Morse
 */
public class A389359 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(1);
    }
    if (k == n) {
      return Z.valueOf(n).add(1);
    }
    return get(n, k - 1).add(get(n - 1, k - 1)).add(get(n - 2, k - 1)).add(1);
  }
}
