package irvine.oeis.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Partitions into parts supplied in nondecreasing order.
 * Repeated sizes correspond to distinct colours.
 * @author Gregory Morse
 */
public class PartSizePartitions extends AbstractSequence {

  private final Sequence mSizes;
  private final List<Integer> mParts = new ArrayList<>();
  private Z[] mCounts = {Z.ONE};
  private Z mPart;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first size to count
   * @param sizes positive part sizes in nondecreasing order
   */
  protected PartSizePartitions(final int offset, final Sequence sizes) {
    super(offset);
    mN = offset - 1;
    mSizes = sizes;
    mPart = sizes.next();
  }

  private void extend(final int limit) {
    while (mPart != null && mPart.compareTo(limit) <= 0) {
      mParts.add(mPart.intValueExact());
      mPart = mSizes.next();
    }
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[0] = Z.ONE;
    for (final int k : mParts) {
      for (int j = k; j <= limit; ++j) {
        mCounts[j] = mCounts[j].add(mCounts[j - k]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      extend(mN + mN / 2);
    }
    return mCounts[mN];
  }
}
