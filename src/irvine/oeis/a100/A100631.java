package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A100631 Triangle read by rows: T(n,k) = 2*(T(n-1,k-1) - T(n-2,k-1) + T(n-1,k)) for 0 &lt; k &lt; n, T(n,0) = T(n,n) = 1.
 * @author Gregory Morse
 */
public class A100631 extends Triangle {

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
    return get(n - 1, k - 1).subtract(get(n - 2, k - 1)).add(get(n - 1, k)).multiply(2);
  }
}
