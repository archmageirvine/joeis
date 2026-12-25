package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A260383 Triangle read by rows: number of spanning trees obtained for an almost-complete bipartite graph by removing k disjoint edges from the complete bipartite graph K n,n with k&lt;=n.
 * @author Gregory Morse
 */
public class A260383 extends BaseTriangle {
  /** Construct the sequence. */
  public A260383() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 1) {
      return Z.ZERO;
    }
    if (n == 2) {
      return Z.valueOf(2 - k);
    }
    return Z.valueOf((long) (n - 2) * n + k).multiply(Z.valueOf(n - 2).pow(k - 1)).multiply(Z.valueOf(n).pow(2L * n - k - 3));
  }
}
