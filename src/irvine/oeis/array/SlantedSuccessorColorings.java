package irvine.oeis.array;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Strip colorings requiring a cyclic successor along a slanted strip.
 * @author Gregory Morse
 */
public class SlantedSuccessorColorings extends Sequence1 {

  private final int mWidth;
  private final int mColors;
  private final boolean mVertical;
  private final int mBase;
  private Z[] mCounts = {Z.ONE};
  private boolean mFirst = true;

  /**
   * Construct the sequence.
   * @param width strip width, at least three
   * @param colors number of colors
   * @param vertical combine antidiagonal edges with vertical rather than horizontal edges
   */
  protected SlantedSuccessorColorings(final int width, final int colors, final boolean vertical) {
    if (width < 3 || colors < 2) {
      throw new IllegalArgumentException();
    }
    mVertical = vertical;
    mWidth = width;
    mColors = colors;
    mBase = 2 * colors;
  }

  // The newest cell has relative color zero. Store its unmet flag in
  // the low bit, then one digit per older cell: twice the difference
  // from its newer neighbor, plus its unmet flag. Thus the oldest color
  // is the sum of all the differences modulo the number of colors.
  private int oldest(final int state) {
    int color = 0;
    for (int s = state / 2; s != 0; s /= mBase) {
      color += s % mBase / 2;
    }
    return color % mColors;
  }

  private int append(final int rest, final int col, final int color, final int need) {
    final int diff = color == 0 ? 0 : mColors - color;
    if (!mVertical && col == 1) {
      // The first cell has no southwest neighbor, so forget it now.
      if (mFirst || mWidth == 3) {
        return need;
      }
      final int skip = (rest / 4 % mColors + diff) % mColors;
      return (rest / (2 * mBase) * mBase + 2 * skip + (rest / 2 & 1)) * 2 + need;
    }
    final int pending = !mVertical && col > 0 && color == 1 ? 0 : rest & 1;
    return (rest / 2 * mBase + 2 * diff + pending) * 2 + need;
  }

  private void cell(final int col) {
    // The departing cell is north for a vertical strip, northeast otherwise.
    final boolean pop = !mFirst && (mVertical || col + 1 < mWidth);
    final int size = pop ? mCounts.length / mBase : mCounts.length;
    final Z[] next = new Z[!mVertical && col == 1 ? (mFirst ? 2 : size) : Math.multiplyExact(size, mBase)];
    for (int s = 0; s < mCounts.length; ++s) {
      final Z count = mCounts[s];
      if (count != null) {
        final int top = pop ? oldest(s) : -1;
        final int other = mVertical
          ? (!mFirst && col + 1 < mWidth ? oldest(s % size) : -1)
          : (col > 0 ? 0 : -1);
        final boolean forced = pop && ((s / size) & 1) != 0;
        final int start = forced ? (top + 1) % mColors : 0;
        final int end = forced ? start + 1 : mColors;
        for (int c = start; c < end; ++c) {
          if (!mVertical && col == 1 && (s & 1) != 0 && c != 1) {
            continue;
          }
          final int target = (c + 1) % mColors;
          final int need = target == top || target == other ? 0 : 1;
          int rest = s % size;
          if (mVertical && other >= 0 && (other + 1) % mColors == c) {
            // Clear the unmet flag of the northeast cell.
            final int place = size / mBase;
            if (((rest / place) & 1) != 0) {
              rest -= place;
            }
          }
          final int key = append(rest, col, c, need);
          next[key] = next[key] == null ? count : next[key].add(count);
        }
      }
    }
    mCounts = next;
  }

  private boolean complete(final int state) {
    for (int s = state / 2; s != 0; s /= mBase) {
      if ((s & 1) != 0) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    if (mFirst) {
      // The top left color is fixed to zero and still needs its successor.
      mCounts = new Z[] {null, Z.ONE};
    } else {
      cell(0);
    }
    for (int col = 1; col < mWidth; ++col) {
      cell(col);
    }
    mFirst = false;
    Z sum = Z.ZERO;
    for (int s = 0; s < mCounts.length; s += 2) {
      if (mCounts[s] != null && complete(s)) {
        sum = sum.add(mCounts[s]);
      }
    }
    return sum;
  }
}
