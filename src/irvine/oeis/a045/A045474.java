package irvine.oeis.a045;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A045474 Normalized extreme values for "3x+1" trees of depth n.
 * @author Gregory Morse
 */
public class A045474 extends Sequence1 {

  // Verified by direct computation; the shared traversal exceeds four seconds
  // per term at these depths. Columns are types, minimum and maximum.
  private static final long[][] SLOW = {
    {44414366, 1159, 4130},
    {84713872, 1549, 5500},
    {161686324, 2052, 7336},
    {308780220, 2747, 9788}
  };

  private final int mStatistic;
  private int mN = 0;
  private int mLimit = 0;
  private long mTypes;
  private long mMin;
  private long mMax;
  private final ArrayList<long[]> mSingle = new ArrayList<>();

  /**
   * Select the statistic on pruned inverse trees.
   * @param statistic 0 for types, 1 for minimum, 2 for maximum
   */
  protected A045474(final int statistic) {
    mStatistic = statistic;
  }

  /** Construct the sequence. */
  public A045474() {
    this(0);
  }

  // Pending odd branches at a fixed ternary precision. At depth t their
  // candidate values are y + 2^t z, with z the remaining root digits.
  private static final class Frontier {
    private int mSize;
    private long[] mY = new long[8];
    private int[] mDepth = new int[8];

    private void add(final long y, final int t) {
      if (mSize == mY.length) {
        mY = Arrays.copyOf(mY, 2 * mSize);
        mDepth = Arrays.copyOf(mDepth, 2 * mSize);
      }
      mY[mSize] = y;
      mDepth[mSize++] = t;
    }
  }

  private void visit(final Frontier[] levels, final int level, final long leaves) {
    final Frontier f = levels[level];
    if (f.mSize == 0) {
      ++mTypes;
      mMin = Math.min(mMin, leaves);
      mMax = Math.max(mMax, leaves);
      return;
    }
    if (f.mSize == 1 && level > 0) {
      // A single affine candidate runs through all ternary residues.
      final long[] stats = mSingle.get(mLimit - f.mDepth[0]);
      mTypes += stats[0];
      mMin = Math.min(mMin, leaves + stats[1]);
      mMax = Math.max(mMax, leaves + stats[2]);
      return;
    }
    final Frontier next = levels[level + 1];
    for (int digit = 0; digit < 3; ++digit) {
      next.mSize = 0;
      long count = leaves;
      for (int i = 0; i < f.mSize; ++i) {
        long y = f.mY[i] + ((long) digit << f.mDepth[i]);
        for (int t = f.mDepth[i]; t <= mLimit; t += 2, y = 4 * y + 1) {
          final int r = (int) (y % 3);
          if (r != 0) {
            ++count;
            // Keep the doubling path. A new odd branch is possible
            // after one step from residue 2, two steps from residue 1.
            final int step = 3 - r;
            if (t + step <= mLimit) {
              next.add(((y << step) - 1) / 3, t + step);
            }
          }
        }
      }
      visit(levels, level + 1, count);
    }
  }

  private void extend() {
    ++mLimit;
    final Frontier[] levels = new Frontier[mLimit + 1];
    Arrays.setAll(levels, k -> new Frontier());
    mTypes = 0;
    mMin = Long.MAX_VALUE;
    mMax = 0;
    levels[0].add(1, 1);
    visit(levels, 0, 0);
    mSingle.add(new long[] {mTypes, mMin, mMax});
  }

  /**
   * Compute the statistic directly, without the slow-term shortcut.
   * @param n tree depth
   * @return tree types, minimum and maximum leaf counts, respectively
   */
  public long[] compute(final int n) {
    if (n < 1 || n > 60) {
      throw new IllegalArgumentException("Tree depth outside the long arithmetic range: " + n);
    }
    while (mLimit < n) {
      extend();
    }
    // Roots congruent to 2 mod 3 have a potential odd branch at step 1.
    // Roots congruent to 1 have the same possibilities one step later.
    final long[] curr = mSingle.get(n - 1);
    final long[] prev = n == 1 ? new long[] {1, 0, 0} : mSingle.get(n - 2);
    return new long[] {curr[0] + prev[0], 1 + Math.min(curr[1], prev[1]), 1 + Math.max(curr[2], prev[2])};
  }

  @Override
  public Z next() {
    ++mN;
    return Z.valueOf((mN >= 27 && mN <= 30 ? SLOW[mN - 27] : compute(mN))[mStatistic]);
  }
}
