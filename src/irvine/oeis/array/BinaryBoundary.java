package irvine.oeis.array;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Binary strips counted by the excess of zeros over ones on the boundary
 * between colors. A cell touching several opposite neighbors counts only once.
 * @author Gregory Morse
 */
public class BinaryBoundary extends AbstractSequence {

  private final int mWidth;
  private final int mMask;
  private final int mExcess;
  private final boolean mHorizontal;
  private final boolean mVertical;
  private final boolean mDiagonal;
  private final boolean mAntidiagonal;
  private int mN = 0;
  private Map<Integer, Z[]> mCounts = new HashMap<>();

  /**
   * Construct the sequence.
   * @param width strip width
   * @param excess required excess (zero fixes the top left cell to zero)
   * @param horizontal include horizontal edges
   * @param vertical include vertical edges
   * @param diagonal include diagonal edges
   * @param antidiagonal include antidiagonal edges
   */
  protected BinaryBoundary(final int width, final int excess, final boolean horizontal, final boolean vertical, final boolean diagonal, final boolean antidiagonal) {
    super(1);
    mWidth = width;
    mMask = (1 << width) - 1;
    mExcess = excess;
    mHorizontal = horizontal;
    mVertical = vertical;
    mDiagonal = diagonal;
    mAntidiagonal = antidiagonal;
  }

  private int within(final int row) {
    if (!mHorizontal) {
      return 0;
    }
    final int changes = (row ^ (row >>> 1)) & (mMask >>> 1);
    return changes | (changes << 1);
  }

  private static int score(final int row, final int marked) {
    return Integer.bitCount(marked) - 2 * Integer.bitCount(row & marked);
  }

  private void append() {
    // The low bits store the last row, the high bits its marked cells.
    // The coefficient at offset i records excess i in all earlier rows.
    final Map<Integer, Z[]> next = new HashMap<>();
    for (final Map.Entry<Integer, Z[]> e : mCounts.entrySet()) {
      final int row = e.getKey() & mMask;
      final Z[] counts = e.getValue();
      for (int r = 0; r <= mMask; ++r) {
        final int vertical = mVertical ? row ^ r : 0;
        final int left = mDiagonal ? ((row << 1) ^ r) & (mMask - 1) : 0;
        final int right = mAntidiagonal ? ((row >>> 1) ^ r) & (mMask >>> 1) : 0;
        final int marked = (e.getKey() >>> mWidth) | vertical | (left >>> 1) | (right << 1);
        final int shift = mWidth + score(row, marked);
        final int key = r | ((within(r) | vertical | left | right) << mWidth);
        final Z[] dest = next.computeIfAbsent(key, k -> new Z[counts.length + 2 * mWidth]);
        for (int i = 0; i < counts.length; ++i) {
          if (counts[i] != null) {
            final int j = i + shift;
            dest[j] = dest[j] == null ? counts[i] : dest[j].add(counts[i]);
          }
        }
      }
    }
    mCounts = next;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      for (int r = 0; r <= mMask; r += mExcess == 0 ? 2 : 1) {
        mCounts.put(r | (within(r) << mWidth), new Z[] {Z.ONE});
      }
    } else {
      append();
    }
    Z total = Z.ZERO;
    for (final Map.Entry<Integer, Z[]> e : mCounts.entrySet()) {
      final int j = (mN - 1) * mWidth + mExcess - score(e.getKey() & mMask, e.getKey() >>> mWidth);
      if (j >= 0 && j < e.getValue().length && e.getValue()[j] != null) {
        total = total.add(e.getValue()[j]);
      }
    }
    return total;
  }
}
