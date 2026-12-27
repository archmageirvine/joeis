package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A131791 Triangle read by rows of 2^n terms for n&gt;=0: let S(n) denote the initial 2^n terms of the partial sums of row n; starting with a single '1' in row 0, generate row n+1 by concatenating S(n) with the terms of S(n) when read in reverse order.
 * @author Gregory Morse
 */
public class A131791 extends Sequence0 {

  private final boolean mGeometric;
  private Z[] mRow = {Z.ONE};
  private int mN;
  private int mK;

  protected A131791(final boolean geometric) {
    mGeometric = geometric;
  }

  /** Construct the sequence. */
  public A131791() {
    this(false);
  }

  static Z[] extend(final Z[] row, final int n, final boolean geometric, final int limit) {
    // Convolve with 1 + x + ... + x^d using a sliding sum.
    final long d = n >= 32 ? Integer.MAX_VALUE : geometric ? (1L << n) - 1 : 1L << (n - 1);
    final Z[] next = new Z[Math.toIntExact(Math.min(limit, row.length + d))];
    Z sum = Z.ZERO;
    for (int k = 0; k < next.length; ++k) {
      if (k < row.length) {
        sum = sum.add(row[k]);
      }
      if (k > d) {
        sum = sum.subtract(row[k - (int) d - 1]);
      }
      next[k] = sum;
    }
    return next;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = extend(mRow, ++mN, mGeometric, Integer.MAX_VALUE);
      mK = 0;
    }
    return mRow[mK++];
  }
}
