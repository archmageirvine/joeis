package irvine.oeis.a355;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.AdditivePartitionStatistic;

/**
 * A355158 Number of partitions of n that contain more nonprime parts than prime parts.
 * @author Gregory Morse
 */
public class A355158 extends Sequence0 {
  private final Fast mPrime = new Fast();
  private final AdditivePartitionStatistic mCounts = new AdditivePartitionStatistic(k -> mPrime.isPrime(k) ? 1 : -1);
  private final int mDirection;
  private int mN = -1;

  /** Construct the sequence. */
  public A355158() {
    this(-1);
  }

  /**
   * Choose a sign for the excess of prime parts over nonprime parts.
   * @param direction negative or positive for the respective strict excess, zero for either
   */
  protected A355158(final int direction) {
    mDirection = direction;
  }

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      if (mDirection <= 0) {
        total = total.add(mCounts.count(mN, -k));
      }
      if (mDirection >= 0) {
        total = total.add(mCounts.count(mN, k));
      }
    }
    return total;
  }
}
