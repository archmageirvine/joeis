package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Counts partitions into a specified number of parts from an increasing sequence.
 * @author Gregory Morse
 */
public class FixedPartPartition extends AbstractSequence {

  private final Sequence mParts;
  private final List<Integer> mSeen = new ArrayList<>();
  private final int mCount;
  private final boolean mDistinct;
  private final boolean mAtMost;
  private Z[][] mCoefficients;
  private Z mPending;
  private boolean mStarted;
  private int mN;

  /**
   * Construct the partition counts.
   * @param offset sequence offset
   * @param parts increasing sequence of allowed part sizes
   * @param count maximum or exact number of parts
   * @param distinct whether a part size can be used only once
   * @param atMost whether to include partitions with fewer parts
   */
  protected FixedPartPartition(final int offset, final Sequence parts, final int count,
                               final boolean distinct, final boolean atMost) {
    super(offset);
    mParts = parts;
    mCount = count;
    mDistinct = distinct;
    mAtMost = atMost;
    mN = offset - 1;
  }

  private void update(final int part, final int k, final int limit) {
    final Z[] lower = mCoefficients[k - 1];
    final Z[] upper = mCoefficients[k];
    for (int n = part; n < limit; ++n) {
      final Z count = lower[n - part];
      if (count != null) {
        upper[n] = upper[n] == null ? count : upper[n].add(count);
      }
    }
  }

  private void rebuild(final int limit) {
    if (!mStarted) {
      mPending = mParts.next();
      mStarted = true;
    }
    while (mPending != null && mPending.compareTo(Z.valueOf(limit)) < 0) {
      final int p = mPending.intValueExact();
      if (p < 0 || !mSeen.isEmpty() && p < mSeen.get(mSeen.size() - 1)) {
        throw new IllegalArgumentException("Invalid order of part sizes");
      }
      if (mSeen.isEmpty() || mSeen.get(mSeen.size() - 1) != p) {
        mSeen.add(p);
      }
      mPending = mParts.next();
    }
    mCoefficients = new Z[mCount + 1][limit];
    mCoefficients[0][0] = Z.ONE;
    for (final int p : mSeen) {
      if (mDistinct) {
        for (int k = mCount; k > 0; --k) {
          update(p, k, limit);
        }
      } else {
        for (int k = 1; k <= mCount; ++k) {
          update(p, k, limit);
        }
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    if (mCoefficients == null || mN >= mCoefficients[0].length) {
      rebuild(mCoefficients == null ? Math.max(16, mN + 1) : Math.multiplyExact(2, mCoefficients[0].length));
    }
    Z total = Z.ZERO;
    for (int k = mAtMost ? 0 : mCount; k <= mCount; ++k) {
      final Z n = mCoefficients[k][mN];
      if (n != null) {
        total = total.add(n);
      }
    }
    return total;
  }
}
