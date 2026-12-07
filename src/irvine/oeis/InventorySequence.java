package irvine.oeis;

import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.util.array.DynamicLongArray;

/**
 * Count earlier terms by their labels, restarting the inventory at the end of each row.
 * @author Gregory Morse
 */
public class InventorySequence extends AbstractSequence {
  private final DynamicLongArray mCounts = new DynamicLongArray();
  private final IntUnaryOperator mLabel;
  private final boolean mStopAtZero;
  private final boolean mIncludeIndex;
  private int mIndex = 0;
  private boolean mPendingIndex = false;
  private int mPreviousIndex = 0;

  /**
   * Construct an inventory of earlier terms.
   * @param offset sequence offset
   * @param label label of a term
   * @param stopAtZero stop at the first missing label rather than past the largest label
   * @param includeIndex output the counted label before proceeding to the next count
   */
  public InventorySequence(final int offset, final IntUnaryOperator label, final boolean stopAtZero, final boolean includeIndex) {
    super(offset);
    mLabel = label;
    mStopAtZero = stopAtZero;
    mIncludeIndex = includeIndex;
  }

  @Override
  public Z next() {
    if (mPendingIndex) {
      mPendingIndex = false;
      mCounts.increment(mLabel.applyAsInt(mPreviousIndex));
      return Z.valueOf(mPreviousIndex);
    }
    final long count = mCounts.get(mIndex);
    mPreviousIndex = mIndex;
    mIndex = (mStopAtZero ? count == 0 : mIndex >= mCounts.length()) ? 0 : mIndex + 1;
    mCounts.increment(mLabel.applyAsInt(Math.toIntExact(count)));
    mPendingIndex = mIncludeIndex;
    return Z.valueOf(count);
  }
}
