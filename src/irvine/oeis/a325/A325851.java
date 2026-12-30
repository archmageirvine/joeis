package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A325851 Number of (strict) compositions of n whose differences of all degrees are nonzero.
 * @author Gregory Morse
 */
public class A325851 extends Sequence0 {

  private final int mOrder;
  private int mN = -1;

  /** Construct the sequence. */
  public A325851() {
    this(1);
  }

  /**
   * Construct the sequence.
   * @param order lowest order of differences required to be nonzero
   */
  protected A325851(final int order) {
    mOrder = order;
  }

  // Keep the last entry in each row of the difference table for this prefix.
  private Z count(final int n, final Z[][] rows, final int depth) {
    if (n == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    final Z[] row = rows[depth];
    outer:
    for (int k = 1; k <= n; ++k) {
      row[0] = Z.valueOf(k);
      for (int j = 1; j <= depth; ++j) {
        row[j] = row[j - 1].subtract(rows[depth - 1][j - 1]);
        if (j >= mOrder && row[j].isZero()) {
          continue outer;
        }
      }
      total = total.add(count(n - k, rows, depth + 1));
    }
    return total;
  }

  @Override
  public Z next() {
    return count(++mN, new Z[mN][mN], 0);
  }
}
