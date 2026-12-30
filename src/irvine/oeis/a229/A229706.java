package irvine.oeis.a229;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A229706 Triangular array read by rows: T(n,k) is the number of unimodal compositions of n with greatest part equal to k; n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A229706 extends Sequence1 {

  private final boolean mStrict;
  private Z[][] mRows = new Z[1][];
  private int mN = 0;
  private int mK = 0;

  /**
   * Construct the triangle.
   * @param strict whether both slopes must be strict
   */
  protected A229706(final boolean strict) {
    mStrict = strict;
  }

  /** Construct the sequence. */
  public A229706() {
    this(false);
  }

  private void extend(final int limit) {
    mRows = new Z[limit + 1][];
    for (int n = 0; n <= limit; ++n) {
      mRows[n] = new Z[n + 1];
    }
    final Z[] slopes = new Z[limit + 1];
    Arrays.fill(slopes, Z.ZERO);
    slopes[0] = Z.ONE;
    for (int k = 1; k <= limit; ++k) {
      for (int n = k; n <= limit; ++n) {
        mRows[n][k] = mStrict || n < 2 * k ? slopes[n - k] : slopes[n - k].add(mRows[n - k][k]);
      }
      // Allow part k on either side of the next peak.
      for (int side = 0; side < 2; ++side) {
        for (int i = k; i <= limit; ++i) {
          final int j = mStrict ? limit - i + k : i;
          slopes[j] = slopes[j].add(slopes[j - k]);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      mK = 1;
      if (++mN == mRows.length) {
        extend(2 * mN);
      }
    }
    return mRows[mN][mK];
  }
}
