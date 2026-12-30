package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A225942 Triangular array read by rows: T(n,k) is the number of f:{1,2,...,n}-&gt;{1,2,...,n} with exactly 2k elements that have a preimage of even (possibly zero) cardinality; n&gt;=0, 0&lt;=k&lt;=floor(n/2).
 * @author Gregory Morse
 */
public class A225942 extends BaseTriangle {

  /** Construct the sequence. */
  public A225942() {
    super(0, 0, 0, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // Each new image flips the parity of exactly one box.
    Z[] row = new Z[n + 1];
    java.util.Arrays.fill(row, Z.ZERO);
    row[n] = Z.ONE;
    for (int i = 0; i < n; ++i) {
      final Z[] next = new Z[n + 1];
      for (int j = 0; j <= n; ++j) {
        final Z up = j == 0 ? Z.ZERO : row[j - 1].multiply(n - j + 1);
        next[j] = j == n ? up : up.add(row[j + 1].multiply(j + 1));
      }
      row = next;
    }
    return row[2 * k];
  }
}
