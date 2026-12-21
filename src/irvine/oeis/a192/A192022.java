package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A192022 Triangle read by rows: T(n,k) is the number of unordered pairs of nodes at distance k in the comb-shaped graph |_|_|...|_| with 2n (n&gt;=1) nodes. The entries in row n are the coefficients of the corresponding Wiener polynomial.
 * @author Gregory Morse
 */
public class A192022 extends LambdaTable {

  private static long path(final int n, final int k) {
    return k > 0 && k < n ? n - k : 0;
  }

  protected A192022(final int offset, final int leaves) {
    super(offset, 1, n -> new Integer[] {1, n + 1}, (n, k) -> Z.valueOf(
      (k == 1 ? (long) leaves * n : k == 2 ? (long) leaves * (leaves - 1) / 2 * n : 0)
        + path(n, k) + 2 * leaves * path(n, k - 1) + leaves * leaves * path(n, k - 2)));
  }

  /** Construct the sequence. */
  public A192022() {
    this(1, 1);
  }
}
