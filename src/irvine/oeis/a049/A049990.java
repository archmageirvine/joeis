package irvine.oeis.a049;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A049990 a(n) is the number of arithmetic progressions of 2 or more positive integers, nondecreasing with sum n.
 * @author Sean A. Irvine
 */
public class A049990 extends Sequence1 {

  private final int mMinLength;
  private long mN = 0;

  protected A049990(final int minLength) {
    mMinLength = minLength;
  }

  /** Construct the sequence. */
  public A049990() {
    this(2);
  }

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long k = mMinLength; k <= mN; ++k) {
      // The first term is positive and the common difference is nonnegative.
      for (long r = mN; r >= k; r -= k * (k - 1) / 2) {
        if (r % k == 0) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
