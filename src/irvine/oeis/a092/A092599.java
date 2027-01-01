package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A092599 Number of those natural numbers x for which sum of decimal digits exceeds x/n.
 * @author Gregory Morse
 */
public class A092599 extends Sequence1 {

  private long mN = 0;
  protected long mLargest;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    mLargest = 0;
    // Once 10^d >= 9*(d+1)*n, no number with more than d digits works.
    for (long x = 1, limit = 10, digits = 1; x < 9 * (digits + 1) * mN; ++x) {
      if (x == limit) {
        ++digits;
        limit *= 10;
      }
      if (Functions.DIGIT_SUM.l(x) * mN > x) {
        ++count;
        mLargest = x;
      }
    }
    return Z.valueOf(count);
  }
}
