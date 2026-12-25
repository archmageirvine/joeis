package irvine.oeis.recur;

import java.util.NavigableSet;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Heinz numbers enumerated in consecutive geometric intervals.
 * @author Gregory Morse
 */
public abstract class BoundedHeinzSequence extends Sequence1 {

  private final NavigableSet<Z> mPending = new TreeSet<>();
  private Z mLower = Z.ZERO;
  private Z mUpper = Z.ONE;

  /**
   * Enumerate the terms in an interval.
   * @param lower exclusive lower limit
   * @param upper inclusive upper limit
   * @param results destination for the terms
   */
  protected abstract void collect(Z lower, Z upper, NavigableSet<Z> results);

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      collect(mLower, mUpper, mPending);
      mLower = mUpper;
      mUpper = mUpper.multiply2();
    }
    return mPending.pollFirst();
  }
}
