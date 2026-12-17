package irvine.oeis.array;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Strip colorings where each cell needs a neighbor of a prescribed color.
 * @author Gregory Morse
 */
public class NeighborColorings extends Sequence1 {

  private final int mWidth;
  private final int mColors;
  private final boolean mHorizontal;
  private final boolean mVertical;
  private final boolean mAntidiagonal;
  private final boolean mCyclic;
  private final long mTop;
  private Map<Long, Z> mCounts = new HashMap<>();
  private boolean mFirst = true;

  /**
   * Construct the sequence.
   * @param width strip width
   * @param colors number of colors
   * @param horizontal allow horizontal edges
   * @param vertical allow vertical edges
   * @param antidiagonal allow antidiagonal edges
   * @param cyclic require the cyclic successor and fix the first color to zero,
   * otherwise require the complementary color
   */
  protected NeighborColorings(final int width, final int colors, final boolean horizontal, final boolean vertical, final boolean antidiagonal, final boolean cyclic) {
    mWidth = width;
    mColors = colors;
    mHorizontal = horizontal;
    mVertical = vertical;
    mAntidiagonal = antidiagonal;
    mCyclic = cyclic;
    long top = 1;
    for (int k = 1; k < width; ++k) {
      top = Math.multiplyExact(top, 2L * colors);
    }
    mTop = top;
    mCounts.put(0L, Z.ONE);
  }

  private int target(final int c) {
    return mCyclic ? (c + 1) % mColors : mColors - 1 - c;
  }

  // The low bit of each base-2q digit marks an unsatisfied cell.
  private void extend(final Map<Long, Z> next, final int col, final long state, final Z count) {
    final int base = 2 * mColors;
    final int north = (int) (state / mTop);
    if ((north & 1) != 0 && !mVertical) {
      return;
    }
    final boolean left = mHorizontal && col > 0;
    final boolean right = mAntidiagonal && col + 1 < mWidth && !mFirst;
    final int west = (int) (state % base);
    final long place = mTop / base;
    final int ne = right ? (int) (state / place % base) : 0;
    final int start = (north & 1) != 0 ? target(north / 2) : 0;
    final int end = (north & 1) != 0 || (mFirst && col == 0 && mCyclic) ? start + 1 : mColors;
    for (int c = start; c < end; ++c) {
      long s = state % mTop;
      if (left && (west & 1) != 0 && target(west / 2) == c) {
        --s;
      }
      if (right && (ne & 1) != 0 && target(ne / 2) == c) {
        s -= place;
      }
      final int want = target(c);
      final boolean found = (left && west / 2 == want) || (right && ne / 2 == want)
        || (mVertical && !mFirst && north / 2 == want);
      next.merge(s * base + 2L * c + (found ? 0 : 1), count, Z::add);
    }
  }

  private boolean complete(final long state) {
    for (long s = state; s != 0; s /= 2 * mColors) {
      if ((s & 1) != 0) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    for (int col = 0; col < mWidth; ++col) {
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        extend(next, col, e.getKey(), e.getValue());
      }
      mCounts = next;
    }
    mFirst = false;
    Z sum = Z.ZERO;
    for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
      if (complete(e.getKey())) {
        sum = sum.add(e.getValue());
      }
    }
    return sum;
  }
}
