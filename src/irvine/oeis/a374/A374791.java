package irvine.oeis.a374;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.SortedRows;

/**
 * A374791 Irregular triangle T(n, k), n &gt;= 0, k = 1..A120880(n), read by rows; the n-th lists the integers m such that A374560(m) = n.
 * @author Gregory Morse
 */
public class A374791 extends SortedRows {

  private final boolean mOr;

  protected A374791(final boolean or) {
    super(0);
    mOr = or;
  }

  /** Construct the sequence. */
  public A374791() {
    this(false);
  }

  private void generate(final List<Z> row, final int n, final long bit, final long x, final long y) {
    if (n == 0) {
      final Z d = Z.valueOf(x + y);
      row.add(d.multiply(d.add(1)).divide2().add(x));
      return;
    }
    final int base = mOr ? 2 : 3;
    final int digit = n % base;
    final int next = n / base;
    if (digit == 0) {
      generate(row, next, 2 * bit, x, y);
    } else {
      if (digit == 1) {
        generate(row, next, 2 * bit, x + bit, y);
        generate(row, next, 2 * bit, x, y + bit);
      }
      if (mOr || digit == 2) {
        generate(row, next, 2 * bit, x + bit, y + bit);
      }
    }
  }

  @Override
  protected void row(final int n, final List<Z> row) {
    generate(row, n, 1, 0, 0);
  }
}
