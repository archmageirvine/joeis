package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A371898 Triangle read by rows: T(n, k) = n * k * (T(n-1, k-1) + T(n-1, k)) for k &gt; 0 with initial values T(n, 0) = 1 and T(i, j) = 0 for j &gt; i.
 * @author Gregory Morse
 */
public class A371898 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(1);
    }
    return Z.valueOf(n).multiply(k).multiply(get(n - 1, k - 1).add(get(n - 1, k)));
  }
}
