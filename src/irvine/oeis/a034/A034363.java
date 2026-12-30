package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.oeis.LinearCodeCounts;
import irvine.oeis.Sequence1;

/**
 * A034363 Triangle of number of linear [ n,k ] ternary codes (n &gt;= 1, k &gt;= 1) without 0 columns.
 * @author Gregory Morse
 */
public class A034363 extends Sequence1 {

  private final LinearCodeCounts mCodes;
  private final boolean mIndecomposable;
  private int mN = 1;
  private int mK = 0;

  protected A034363(final int q, final boolean simple, final boolean indecomposable) {
    mCodes = new LinearCodeCounts(q, simple);
    mIndecomposable = indecomposable;
  }

  /** Construct the sequence. */
  public A034363() {
    this(3, false, false);
  }

  @Override
  public Z next() {
    // Omit the decomposable full-rank code after the singleton row.
    if (++mK > (mIndecomposable ? Math.max(1, mN - 1) : mN)) {
      ++mN;
      mK = 1;
    }
    return mIndecomposable ? mCodes.connected(mN, mK) : mCodes.count(mN, mK);
  }
}
