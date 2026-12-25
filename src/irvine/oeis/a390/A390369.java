package irvine.oeis.a390;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A390369 Triangle read by rows: T(n,0) = T(n,n) = 0 and T(n,k) = T(n, k-1) + T(n-1, k-1) + T(n-2, k-1) + 1 for 0 &lt; k &lt; n.
 * @author Gregory Morse
 */
public class A390369 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ZERO;
    }
    if (k == 0) {
      return Z.valueOf(0);
    }
    if (k == n) {
      return Z.valueOf(0);
    }
    return get(n, k - 1).add(get(n - 1, k - 1)).add(get(n - 2, k - 1)).add(1);
  }
}
