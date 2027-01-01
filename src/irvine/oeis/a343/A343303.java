package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.DivisorSumFilter;

/**
 * A343303 Numbers in A231626 but not in A343302; first of 5 consecutive deficient numbers in arithmetic progression with common difference &gt; 1.
 * @author Gregory Morse
 */
public class A343303 extends DivisorSumFilter {

  private long mPrevious = 0;
  private long mGap = 0;
  private int mRun = 0;

  /** Construct the sequence. */
  public A343303() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    if (sum >= 2 * n) {
      return false;
    }
    final long gap = n - mPrevious;
    mRun = gap == mGap ? mRun + 1 : 1;
    mGap = gap;
    mPrevious = n;
    return gap > 1 && mRun >= 4;
  }

  @Override
  public Z next() {
    return super.next().subtract(4 * mGap);
  }
}
