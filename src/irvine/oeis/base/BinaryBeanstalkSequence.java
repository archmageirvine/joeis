package irvine.oeis.base;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * The infinite branch for subtraction of a binary digit statistic.
 * @author Gregory Morse
 */
public class BinaryBeanstalkSequence extends Sequence0 {

  private final boolean mRuns;
  private final boolean mReverse;
  private final Deque<Z> mPending = new ArrayDeque<>();
  private Z mAnchor = Z.ZERO;

  /**
   * Construct the sequence.
   * @param runs subtract the number of runs instead of the number of ones
   * @param reverse whether to output the subsections in descending order
   */
  protected BinaryBeanstalkSequence(final boolean runs, final boolean reverse) {
    mRuns = runs;
    mReverse = reverse;
    mPending.add(Z.ZERO);
  }

  @Override
  public Z next() {
    if (mPending.isEmpty()) {
      final Z next = mAnchor.shiftLeft(1).add(mRuns ? 2 : 1);
      // The descending path from the next anchor cannot skip the current one.
      for (Z k = next; !k.equals(mAnchor); k = k.subtract(weight(k))) {
        if (mReverse) {
          mPending.addLast(k);
        } else {
          mPending.addFirst(k);
        }
      }
      mAnchor = next;
    }
    return mPending.pop();
  }

  private int weight(final Z value) {
    return (mRuns ? value.xor(value.shiftRight(1)) : value).bitCount();
  }
}
