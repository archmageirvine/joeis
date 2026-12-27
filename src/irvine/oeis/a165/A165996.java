package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A165996 Triangle read by rows: T(n,0) = (n+1)^2, T(n,k) = T(n,k-1) + T(n-1,k) for 0 &lt; k &lt; n, and T(n,n) = T(n,n-1).
 * @author Gregory Morse
 */
public class A165996 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(n).add(1).square();
    }
    return get(n, k - 1).add(get(n - 1, k));
  }
}
