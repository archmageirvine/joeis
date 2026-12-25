package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A291774 Triangle read by rows: chromatic invariant T(n,m) of the complete bipartite graph K_{m,n}.
 * @author Gregory Morse
 */
public class A291774 extends BaseTriangle {
  /** Construct the sequence. */
  public A291774() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 0; j < k; ++j) {
      final Z term = Functions.FACTORIAL.z(j).multiply(Z.valueOf(j + 1).pow(n)).multiply(Functions.STIRLING2.z(k, j + 2));
      sum = sum.signedAdd(((j + k) & 1) == 0, term);
    }
    return sum;
  }
}
