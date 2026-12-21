package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A108746 Triangle read by rows: T(n,k) is number of Dyck paths of semilength n and having k peaks that are not of the form uudd (here u=(1,1), d=(1,-1)).
 * @author Gregory Morse
 */
public class A108746 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // G = 1 + z G (G - 1 + t + z - tz).
    Z sum = get(n - 1, k - 1).add(get(n - 2, k)).subtract(get(n - 2, k - 1));
    for (int j = 1; j < n; ++j) {
      for (int i = Math.max(0, k - n + 1 + j); i <= Math.min(j, k); ++i) {
        sum = sum.add(get(j, i).multiply(get(n - 1 - j, k - i)));
      }
    }
    return sum;
  }
}
