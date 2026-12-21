package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;

/**
 * Either half of the greedy Wythoff construction with prescribed gaps.
 * @author Gregory Morse
 */
public class GenWythoffSequence extends Sequence1 {
  private final Sequence mGaps;
  private final boolean mUpper;
  private final Queue<Z> mPending = new ArrayDeque<>();
  private Z mLowerTerm = Z.ZERO;

  /**
   * Construct one of the two sequences.
   * @param gaps the nondecreasing positive gaps between paired terms
   * @param upper whether to return the upper terms
   */
  protected GenWythoffSequence(final Sequence gaps, final boolean upper) {
    mGaps = gaps;
    mUpper = upper;
  }

  @Override
  public Z next() {
    mLowerTerm = mLowerTerm.add(1);
    // Both halves are increasing. Below the current lower term no used value
    // can affect the mex; the remaining used upper terms are already sorted.
    while (mLowerTerm.equals(mPending.peek())) {
      mPending.remove();
      mLowerTerm = mLowerTerm.add(1);
    }
    final Z upper = mLowerTerm.add(mGaps.next());
    mPending.add(upper);
    return mUpper ? upper : mLowerTerm;
  }
}
