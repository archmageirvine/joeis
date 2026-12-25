package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A308654 The overpartition triangle: T(n,k) is the number of overpartitions of n with exactly k positive integer parts, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A308654 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z total = Z.ZERO;
    for (int j = 0; j < k; ++j) {
      total = total.add(get(n - k, j));
    }
    return get(n - k, k).add(total.multiply2());
  }
}
