package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.z.Z;

/**
 * Partitions with one part satisfying a specified condition.
 * @author Gregory Morse
 */
public class UniquePartPartitions extends AbstractSequence {

  private final IntPredicate mSelect;
  private final boolean mStrict;
  private final boolean mRepeat;
  private final List<Integer> mSelected = new ArrayList<>();
  private Z[] mCounts = {Z.ONE};
  private int mN;

  /**
   * Construct the sequence.
   * @param offset initial index
   * @param strict require distinct parts
   * @param repeat allow copies of the one selected value
   * @param select condition on a part
   */
  protected UniquePartPartitions(final int offset, final boolean strict, final boolean repeat, final IntPredicate select) {
    super(offset);
    mN = offset - 1;
    mStrict = strict;
    mRepeat = repeat;
    mSelect = select;
  }

  // First count partitions avoiding every selected part.
  private void expand(final int limit) {
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[0] = Z.ONE;
    mSelected.clear();
    for (int k = 1; k <= limit; ++k) {
      if (mSelect.test(k)) {
        mSelected.add(k);
      } else if (mStrict) {
        for (int j = limit; j >= k; --j) {
          mCounts[j] = mCounts[j].add(mCounts[j - k]);
        }
      } else {
        PartDivisorPartitions.addUnrestricted(mCounts, k);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      expand(2 * mN - 1);
    }
    Z sum = Z.ZERO;
    for (final int k : mSelected) {
      if (k > mN) {
        break;
      }
      sum = sum.add(mCounts[mN - k]);
      if (mRepeat) {
        for (int j = mN - 2 * k; j >= 0; j -= k) {
          sum = sum.add(mCounts[j]);
        }
      }
    }
    return sum;
  }
}
