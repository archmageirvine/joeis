package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A325057 Number of positive integers k &lt;= prime(n)# so that (k mod p_1) &lt; (k mod p_2) &lt; ... &lt; (k mod p_n).
 * @author Gregory Morse
 */
public class A325057 extends Sequence0 {

  private final boolean mStrict;
  private Z[] mRow = {Z.ONE};
  private int mN = -1;

  protected A325057(final boolean strict) {
    mStrict = strict;
  }

  /** Construct the sequence. */
  public A325057() {
    this(true);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Prefix sums indexed by the last residue, or by the last part minus one.
    final Z[] row = new Z[Functions.PRIME.i(mN)];
    Z sum = Z.ZERO;
    for (int k = 0; k < row.length; ++k) {
      final int j = k - (mStrict && mN > 1 ? 1 : 0);
      if (j >= 0) {
        sum = sum.add(mRow[Math.min(j, mRow.length - 1)]);
      }
      row[k] = sum;
    }
    mRow = row;
    return sum;
  }
}
