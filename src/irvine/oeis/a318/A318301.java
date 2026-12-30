package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A318301 Triangle T(n, k) read by rows: T(0, 0) = 1 and T(n, k) = Sum_{i=0..k-1} T(n, i) + Sum_{i=k..n-1} T(n-1, i).
 * @author Gregory Morse
 */
public class A318301 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n < 2 ? Z.ONE : get(n - 1, n - 1).multiply2();
    }
    return get(n, k - 1).multiply2().subtract(get(n - 1, k - 1));
  }
}
