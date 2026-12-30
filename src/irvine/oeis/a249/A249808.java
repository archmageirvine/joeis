package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a055.A055396;
import irvine.util.array.DynamicIntArray;

/**
 * A249808 Triangular table read by rows, a lower right triangular region of square array A(n,k) is the number of times prime p_k has occurred as the smallest prime factor of numbers 1..n.
 * @author Gregory Morse
 */
public class A249808 extends Sequence1 {

  private final A055396 mLeast = new A055396();
  private final DynamicIntArray mCounts = new DynamicIntArray();
  private final boolean mTrim;
  private int mN;
  private int mWidth;
  private int mK;

  protected A249808(final boolean trim) {
    mTrim = trim;
  }

  /** Construct the sequence. */
  public A249808() {
    this(false);
  }

  @Override
  public Z next() {
    if (mK == mWidth) {
      ++mN;
      final int rank = mLeast.next().intValueExact();
      if (mN > 1) {
        mCounts.increment(rank);
      }
      mWidth = mTrim ? Math.max(1, Math.max(rank, mWidth)) : mN;
      mK = 0;
    }
    return Z.valueOf(mCounts.get(++mK));
  }
}
