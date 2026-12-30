package irvine.oeis.a371;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.SortedRows;

/**
 * A371257 Irregular triangle T(n, k), n &gt;= 0, k = 1..2^A005811(n), read by rows; the n-th row lists the numbers m such that A371256(m) = n.
 * @author Gregory Morse
 */
public class A371257 extends SortedRows {

  private final boolean mBalanced;

  protected A371257(final boolean balanced) {
    super(0);
    mBalanced = balanced;
  }

  /** Construct the sequence. */
  public A371257() {
    this(false);
  }

  private void generate(final List<Z> row, final int n, final int bit, final int prev, final Z prefix) {
    if (bit < 0) {
      row.add(prefix);
      return;
    }
    final boolean change = ((n ^ (n >>> 1)) & (1 << bit)) != 0;
    for (int d = mBalanced ? -1 : 0; d <= (mBalanced ? 1 : 2); ++d) {
      if ((d != prev) == change && (!prefix.isZero() || d > 0)) {
        generate(row, n, bit - 1, d, prefix.multiply(3).add(d));
      }
    }
  }

  @Override
  protected void row(final int n, final List<Z> row) {
    generate(row, n, 31 - Integer.numberOfLeadingZeros(n), 0, Z.ZERO);
  }
}
