package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A136018 Triangle read by rows: r(n,k) = g(n,n-k), where g(n,k) is the number of ideals of size k in a garland (or double fence) of order n (see A137278).
 * @author Gregory Morse
 */
public class A136018 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n <= 2) {
      return n == 2 && k == 1 ? Z.TWO : Z.ONE;
    }
    // The full row of A137278 is symmetric about its middle term.
    return get(n - 1, Math.abs(k - 1)).add(get(n - 1, k)).add(get(n - 1, k + 1))
      .subtract(get(n - 2, k)).subtract(get(n - 3, k));
  }
}
