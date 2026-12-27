package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A335330 Triangle read by rows: T(n,k) is the number of k-colored graphs on n nodes with restricted labels, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A335330 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    // Append a final nonempty class; each edge to an earlier class is optional.
    Z sum = Z.ZERO;
    for (int j = k - 1; j < n; ++j) {
      sum = sum.add(get(j, k - 1).shiftLeft((long) j * (n - j)));
    }
    return sum;
  }
}
