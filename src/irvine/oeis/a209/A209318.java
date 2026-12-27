package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a008.A008284;
import irvine.oeis.triangle.LambdaTable;

/**
 * A209318 Number T(n,k) of partitions of n with k parts in which no part occurs more than twice; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=A055086(n), read by rows.
 * @author Gregory Morse
 */
public class A209318 extends LambdaTable {

  private final A008284 mPartitions = new A008284();

  /** Construct the sequence. */
  public A209318() {
    super(0, 0, n -> new Integer[] {0, Functions.SQRT.i(4L * n + 1) - 1}, null);
    mLambda = this::count;
  }

  private Z partitions(final int n, final int k) {
    return k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : mPartitions.a(n, k);
  }

  private Z count(final int n, final int k) {
    // Product (1-y^3*x^(3j))/(1-y*x^j), where the numerator selects distinct parts.
    Z total = partitions(n, k);
    for (int j = 1; 3 * j <= k; ++j) {
      final int shift = j * (j - 1) / 2;
      final int ordinary = k - 3 * j;
      Z contribution = Z.ZERO;
      for (int s = j + shift; 3 * s + ordinary <= n; ++s) {
        contribution = contribution.add(partitions(s - shift, j).multiply(partitions(n - 3 * s, ordinary)));
      }
      total = (j & 1) == 0 ? total.add(contribution) : total.subtract(contribution);
    }
    return total;
  }
}
