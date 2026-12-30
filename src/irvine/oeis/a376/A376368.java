package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A376368 Least number k with a partition k = x_1 + ... + x_j such that the multinomial coefficient k!/(x_1! * ... * x_j!) is equal to n.
 * @author Gregory Morse
 */
public class A376368 extends AbstractSequence {

  private final boolean mFirst;
  private long mN;

  /**
   * Construct the sequence.
   * @param first return the earliest row rather than the number of occurrences
   */
  protected A376368(final boolean first) {
    super(first ? 1 : 2);
    mFirst = first;
    mN = getOffset() - 1;
  }

  /** Construct the sequence. */
  public A376368() {
    this(true);
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    // The split (1, n-1) contributes once. Other rows k require C(k,2) <= n.
    long total = 1;
    for (long k = 3; k < mN && k * (k - 1) / 2 <= mN; ++k) {
      final long ways = A376663.count(k, 1, mN);
      if (mFirst && ways > 0) {
        return Z.valueOf(k);
      }
      total += ways;
    }
    return Z.valueOf(mFirst ? mN : total);
  }
}
