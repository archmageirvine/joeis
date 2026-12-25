package irvine.oeis.a295;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A295555 Generalized Pascal triangle read by rows: add the four terms that are right above you, three rows back.
 * @author Gregory Morse
 */
public class A295555 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (n == 2 && k == 1) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(1);
    }
    if (k == n) {
      return Z.valueOf(1);
    }
    return get(n - 3, k - 3).add(get(n - 3, k - 2)).add(get(n - 3, k - 1)).add(get(n - 3, k));
  }
}
