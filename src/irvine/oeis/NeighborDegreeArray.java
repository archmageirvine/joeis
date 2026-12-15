package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Partitions of a rectangular array into color classes with restrictions
 * on the number of equal or unequal orthogonal neighbors at each cell.
 * @author Gregory Morse
 */
public class NeighborDegreeArray extends UpperLeftTriangle {

  /** Permitted numbers of qualifying neighbors. */
  public enum Degree {
    /** Exactly one. */
    ONE(2),
    /** Exactly two. */
    TWO(4),
    /** One or two. */
    ONE_OR_TWO(6),
    /** At most two. */
    AT_MOST_TWO(7),
    /** At least one. */
    POSITIVE(30),
    /** An even number. */
    EVEN(21),
    /** An odd number. */
    ODD(10),
    /** None. */
    ZERO(1),
    /** At most one. */
    AT_MOST_ONE(3),
    /** Zero or two. */
    ZERO_OR_TWO(5);

    private final int mMask;

    Degree(final int mask) {
      mMask = mask;
    }
  }

  private final int mColors;
  private final Degree mDegree;
  private final boolean mUnequal;
  private final int mScale;
  private final boolean mBalanced;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array.
   * @param colors maximum number of colors
   * @param degree allowed degrees
   * @param unequal count neighbors of different colors rather than equal ones
   * @param scale multiplier for both dimensions
   */
  public NeighborDegreeArray(final int colors, final Degree degree, final boolean unequal, final int scale) {
    this(colors, degree, unequal, scale, false);
  }

  /**
   * Construct the array with optional balancing across all colors.
   * @param colors maximum number of colors
   * @param degree allowed degrees
   * @param unequal count neighbors of different colors rather than equal ones
   * @param scale multiplier for both dimensions
   * @param balanced require all color frequencies to differ by at most one
   */
  public NeighborDegreeArray(final int colors, final Degree degree, final boolean unequal, final int scale, final boolean balanced) {
    super(1, 1, 1, -1);
    mBalanced = balanced;
    mColors = colors;
    mDegree = degree;
    mUnequal = unequal;
    mScale = scale;
    hasRAM(true);
  }

  private int edge(final int old, final int color) {
    return old != 0 && ((old >>> 2) != color) == mUnequal ? 1 : 0;
  }

  private final class Strip {
    private final int mWidth;
    private final char[] mKey;
    private final int[] mNames = new int[mColors + 1];
    private final List<Z> mTotals = new ArrayList<>();
    private Map<String, Z> mCounts;

    private Strip(final int width) {
      mWidth = width;
      mKey = new char[width + 1 + (mBalanced ? 2 * mColors : 0)];
      mCounts = Map.of(new String(mKey), Z.ONE);
    }

    // After processing the right neighbor the only unexamined edge
    // leads down. The two low bits say whether it may contribute 0 or 1.
    private int allowed(final int degree) {
      return (mDegree.mMask >>> degree) & 3;
    }

    private int frequency(final String state, final int color) {
      final int j = mWidth + 2 * color;
      return (state.charAt(j - 1) << 16) | state.charAt(j);
    }

    private String key(final String state, final int j, final int left, final int cell, final int used) {
      // Relabel visible colors in order of appearance. Previously used
      // colors that disappeared may still be chosen independently.
      Arrays.fill(mNames, 0);
      int next = 0;
      for (int k = 0; k < mWidth; ++k) {
        final int v = k == j ? cell : k == j - 1 ? left : state.charAt(k);
        final int color = v >>> 2;
        if (color != 0 && mNames[color] == 0) {
          mNames[color] = ++next;
        }
        mKey[k] = (char) ((mNames[color] << 2) | (v & 3));
      }
      mKey[mWidth] = (char) used;
      if (mBalanced) {
        // Relabel the frequencies with the frontier. Colors absent from
        // the frontier still have a frequency and may reappear later.
        for (int c = 1; c <= mColors; ++c) {
          if (mNames[c] == 0) {
            mNames[c] = ++next;
          }
          final int count = frequency(state, c) + (c == (cell >>> 2) ? 1 : 0);
          final int pos = mWidth + 2 * mNames[c];
          mKey[pos - 1] = (char) (count >>> 16);
          mKey[pos] = (char) count;
        }
      }
      return new String(mKey);
    }

    private void advance(final int j) {
      final Map<String, Z> next = new HashMap<>();
      for (final Map.Entry<String, Z> entry : mCounts.entrySet()) {
        final String state = entry.getKey();
        final int top = state.charAt(j);
        final int left = j == 0 ? 0 : state.charAt(j - 1);
        final int used = state.charAt(mWidth);
        for (int c = 1; c <= Math.min(used + 1, mColors); ++c) {
          final int up = edge(top, c);
          if (top != 0 && (top & (1 << up)) == 0) {
            continue;
          }
          final int horizontal = edge(left, c);
          final int mask = allowed((left & 3) + horizontal);
          if (j > 0 && mask == 0) {
            continue;
          }
          // Until its right neighbor arrives, retain the actual degree.
          final int degree = up + horizontal;
          final int code = j + 1 == mWidth ? allowed(degree) : degree;
          if (j + 1 < mWidth || code != 0) {
            final String s = key(state, j, (left & ~3) | mask, (c << 2) | code, Math.max(c, used));
            next.merge(s, entry.getValue(), Z::add);
          }
        }
      }
      mCounts = next;
    }

    private boolean complete(final String state) {
      for (int j = 0; j < mWidth; ++j) {
        if ((state.charAt(j) & 1) == 0) {
          return false;
        }
      }
      if (mBalanced) {
        int min = Integer.MAX_VALUE;
        int max = 0;
        for (int c = 1; c <= mColors; ++c) {
          final int count = frequency(state, c);
          min = Math.min(min, count);
          max = Math.max(max, count);
        }
        return max - min <= 1;
      }
      return true;
    }

    private Z count(final int height) {
      while (mTotals.size() < height) {
        for (int j = 0; j < mWidth; ++j) {
          advance(j);
        }
        Z total = Z.ZERO;
        for (final Map.Entry<String, Z> entry : mCounts.entrySet()) {
          if (complete(entry.getKey())) {
            total = total.add(entry.getValue());
          }
        }
        mTotals.add(total);
      }
      return mTotals.get(height - 1);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // Transposition preserves partitions, even though their labels change.
    return mStrips.computeIfAbsent(mScale * Math.min(n, k), Strip::new).count(mScale * Math.max(n, k));
  }
}
