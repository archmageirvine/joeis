package irvine.oeis.a386;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A386973 Triangle read by rows: T(n, k) is the number of connected endofunctions on [n] with k preimageless nodes. (n &gt;= 1, 0 &lt;= k &lt; n).
 * @author Gregory Morse
 */
public class A386973 extends Triangle {

  /** Construct the sequence. */
  public A386973() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int row, final int k) {
    final long n = row + 1L;
    if (k == 0) {
      return Functions.FACTORIAL.z(row);
    }
    return get(row - 1, k).multiply(n).add(get(row - 1, k - 1).multiply(n * (n - k)).divide(k));
  }
}
