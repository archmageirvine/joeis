package irvine.oeis.a369;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A369199 Irregular triangle read by rows where T(n,k) is the number of labeled loop-graphs covering n vertices with k edges.
 * @author Gregory Morse
 */
public class A369199 extends LambdaTable {

  // Inclusion-exclusion over isolated vertices.
  static Z count(final long n, final long k, final boolean loops) {
    Z sum = Z.ZERO;
    for (long j = 0; j <= n; ++j) {
      final long edges = j * (loops ? j + 1L : j - 1L) / 2;
      sum = sum.signedAdd(((n - j) & 1) == 0, Binomial.binomial(n, j).multiply(Binomial.binomial(edges, k)));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A369199() {
    super(0, 0, n -> new Integer[] {0, n * (n + 1) / 2}, (n, k) -> count(n, k, true));
  }
}
