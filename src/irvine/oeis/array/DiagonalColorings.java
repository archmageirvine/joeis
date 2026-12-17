package irvine.oeis.array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Count arrays whose cells require a prescribed neighbor on a diagonal.
 * Diagonal moves preserve checkerboard color, so the two halves are independent.
 * @author Gregory Morse
 */
public class DiagonalColorings extends UpperLeftTriangle {

  /** Part of the board being colored. */
  public enum Side {
    /** Contains the top left cell. */
    WHITE,
    /** Does not contain the top left cell. */
    BLACK,
    /** Entire board. */
    BOTH
  }

  /** Required neighbor. */
  public enum Rule {
    /** Complementary color. */
    COMPLEMENT,
    /** Successor modulo the number of colors. */
    CYCLIC,
    /** Cyclic successor, also forbidding equal neighbors. */
    PROPER
  }

  private final int mColors;
  private final int mShift;
  private final Side mSide;
  private final Rule mRule;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array by antidiagonals.
   * @param colors number of colors
   * @param shift amount added to each dimension
   * @param side checkerboard color or both
   * @param rule neighbor condition
   */
  public DiagonalColorings(final int colors, final int shift, final Side side, final Rule rule) {
    super(1, 1, 1, -1);
    hasRAM(true);
    mColors = colors;
    mShift = shift;
    mSide = side;
    mRule = rule;
  }

  private int target(final int c) {
    return mRule == Rule.COMPLEMENT ? mColors - 1 - c : (c + 1) % mColors;
  }

  // Digits store twice the color, plus one if the required neighbor is still missing.
  private final class Strip {
    private final int mWidth;
    private final int mParity;
    private final int mBase = 2 * mColors;
    private final List<Z> mTotals = new ArrayList<>();
    private Map<Long, Z> mCounts = new HashMap<>();

    private Strip(final int width, final int parity) {
      mWidth = width;
      mParity = parity;
      mCounts.put(0L, Z.ONE);
    }

    private boolean complete(final long state) {
      for (long s = state; s != 0; s /= mBase) {
        if ((s & 1) != 0) {
          return false;
        }
      }
      return true;
    }

    private void cell(final int col, final long place) {
      final boolean left = !mTotals.isEmpty() && col > 0;
      final boolean right = !mTotals.isEmpty() && col + 1 < mWidth;
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        // The northwest cell leaves the frontier. The northeast cell
        // is the northwest cell for the next step along this row.
        final long state = e.getKey();
        final int nw = left ? (int) (state % mBase) : 0;
        final long rest = col == 0 ? state : state / mBase;
        final int ne = right ? (int) (rest % mBase) : 0;
        final int start = (nw & 1) != 0 ? target(nw / 2) : 0;
        final int end = (nw & 1) != 0 ? start + 1 : mColors;
        for (int c = start; c < end; ++c) {
          if (mRule == Rule.PROPER && ((left && nw / 2 == c) || (right && ne / 2 == c))) {
            continue;
          }
          final int want = target(c);
          final boolean found = (left && nw / 2 == want) || (right && ne / 2 == want);
          final long updated = (ne & 1) != 0 && target(ne / 2) == c ? rest - 1 : rest;
          long s = updated + place * (2L * c + (found ? 0 : 1));
          if (col == mWidth - 2) {
            if ((s & 1) != 0) {
              continue;
            }
            s /= mBase;
          }
          next.merge(s, e.getValue(), Z::add);
        }
      }
      mCounts = next;
    }

    private Z count(final int height) {
      while (mTotals.size() < height) {
        final int first = (mParity + mTotals.size()) & 1;
        long place = 1;
        for (int j = 0; j < (mWidth - first) / 2; ++j) {
          place = Math.multiplyExact(place, mBase);
        }
        Math.multiplyExact(place, mBase);
        for (int col = first; col < mWidth; col += 2) {
          cell(col, place);
        }
        Z sum = Z.ZERO;
        for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
          if (complete(e.getKey())) {
            sum = sum.add(e.getValue());
          }
        }
        mTotals.add(sum);
      }
      return mTotals.get(height - 1);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k) + mShift;
    final int height = Math.max(n, k) + mShift;
    if (width == 1) {
      return height == 1 && mSide == Side.BLACK ? Z.ONE : Z.ZERO;
    }
    Z result = Z.ONE;
    if (mSide != Side.BLACK) {
      result = mStrips.computeIfAbsent(2 * width, w -> new Strip(width, 0)).count(height);
    }
    if (mSide != Side.WHITE) {
      result = result.multiply(mStrips.computeIfAbsent(2 * width + 1, w -> new Strip(width, 1)).count(height));
    }
    // A common cyclic shift fixes exactly one designated cell to zero.
    return mRule == Rule.COMPLEMENT ? result : result.divide(mColors);
  }
}
