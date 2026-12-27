package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * First primes in runs of consecutive primes that are sums of two squares.
 * @author Gregory Morse
 */
public class ConsecutiveTwoSquarePrimes extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final Z[] mRecent;
  private int mRun = 0;
  private int mSlot = 0;

  /**
   * Choose the run length.
   * @param length number of consecutive primes
   */
  protected ConsecutiveTwoSquarePrimes(final int length) {
    mRecent = new Z[length];
  }

  @Override
  public Z next() {
    do {
      final Z p = mPrimes.next();
      mRecent[mSlot] = p;
      mSlot = (mSlot + 1) % mRecent.length;
      mRun = p.equals(Z.TWO) || p.mod(4) == 1 ? mRun + 1 : 0;
    } while (mRun < mRecent.length);
    return mRecent[mSlot];
  }
}
