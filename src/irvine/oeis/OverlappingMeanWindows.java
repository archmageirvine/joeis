package irvine.oeis;

import irvine.math.z.Z;

/**
 * Two overlapping windows with a prescribed split into parts of equal mean.
 * @author Gregory Morse
 */
public class OverlappingMeanWindows extends Sequence1 {

  private final int mSize;
  private final boolean mAvoid;
  private final int[] mMiddle;
  private final int[] mEnds = new int[35];
  private int mN = 0;
  private int mCount;
  private long mPartial;
  private long mSingles;
  private Z mTotal;

  /**
   * Construct the sequence.
   * @param width window length (3 to 7)
   * @param size size of one part
   * @param avoid require neither window to admit a split
   */
  protected OverlappingMeanWindows(final int width, final int size, final boolean avoid) {
    if (width < 3 || width > 7 || size < 1 || size >= width) {
      throw new IllegalArgumentException();
    }
    mMiddle = new int[width - 1];
    mSize = Math.min(size, width - size);
    mAvoid = avoid;
  }

  // The part not containing the endpoint determines that endpoint uniquely.
  private void ends(final int start, final int left, final int size, final long sum, final long total) {
    if (left == 0) {
      final long t = sum * (mMiddle.length + 1);
      if (t % size == 0) {
        final long x = t / size - total;
        if (x >= mMiddle[mMiddle.length - 1] - mN && x <= mN) {
          for (int j = 0; j < mCount; ++j) {
            if (mEnds[j] == x) {
              return;
            }
          }
          mEnds[mCount++] = (int) x;
        }
      }
      return;
    }
    for (int i = start; i <= mMiddle.length - left; ++i) {
      if (i == start || mMiddle[i] != mMiddle[i - 1]) {
        ends(i + 1, left - 1, size, sum + mMiddle[i], total);
      }
    }
  }

  private void count(final long total, final int permutations) {
    mCount = 0;
    ends(0, mSize, mSize, 0, total);
    final int other = mMiddle.length + 1 - mSize;
    if (other != mSize) {
      ends(0, other, other, 0, total);
    }
    // Normalize the minimum middle letter to zero. A word of span s
    // has n + 1 - s translations. Either endpoint can be chosen first.
    final int max = mMiddle[mMiddle.length - 1];
    long pairs = 0;
    long single = 0;
    for (int i = 0; i < mCount; ++i) {
      final int lo = Math.min(0, mEnds[i]);
      final int hi = Math.max(max, mEnds[i]);
      final long shifts = mN + 1L - hi + lo;
      single += shifts;
      pairs += shifts;
      for (int j = 0; j < i; ++j) {
        pairs += 2 * Math.max(0L, mN + 1L - Math.max(hi, mEnds[j]) + Math.min(lo, mEnds[j]));
      }
    }
    mPartial += pairs * permutations;
    if (mAvoid) {
      mSingles += single * permutations;
    }
    if (mPartial >= 1L << 60) {
      flush();
    }
  }

  private void flush() {
    mTotal = mTotal.add(mPartial).subtract(Z.valueOf(mSingles).multiply(2L * (mN + 1L)));
    mPartial = 0;
    mSingles = 0;
  }

  private void search(final int pos, final int run, final int permutations, final long total) {
    if (pos == mMiddle.length) {
      count(total, permutations);
      return;
    }
    final int prev = mMiddle[pos - 1];
    for (int k = prev; k <= mN; ++k) {
      mMiddle[pos] = k;
      final int r = k == prev ? run + 1 : 1;
      search(pos + 1, r, permutations * (pos + 1) / r, total + k);
    }
  }

  @Override
  public Z next() {
    ++mN;
    // Inclusion-exclusion for avoiding a split in both windows.
    mTotal = mAvoid ? Z.valueOf(mN + 1L).pow(mMiddle.length + 2) : Z.ZERO;
    search(1, 1, 1, 0);
    flush();
    return mTotal;
  }
}
