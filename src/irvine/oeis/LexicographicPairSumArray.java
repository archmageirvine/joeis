package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Rectangles with lexicographically ordered rows and columns of adjacent pair sums.
 * @author Gregory Morse
 */
public final class LexicographicPairSumArray {

  private final int mBase;
  private final Map<Integer, List<Z>> mCounts = new HashMap<>();
  private Strip mStrip;

  /**
   * Define the alphabet of the array.
   * @param maximum largest entry (positive)
   */
  public LexicographicPairSumArray(final int maximum) {
    if (maximum < 1) {
      throw new IllegalArgumentException();
    }
    mBase = maximum + 1;
  }

  private static Z add(final Z a, final Z b) {
    return a == null ? b : b == null ? a : a.add(b);
  }

  private int bound(final int k) {
    return Math.max(0, Math.min(mBase, k));
  }

  private final class Strip {
    private final int mWidth;
    private final int mWords;
    private final int mMasks;
    private final int mPlane;
    private final int mCells;
    private final Z[] mState;
    private int mHeight = 1;

    private Strip(final int width) {
      mWidth = width;
      int words = 1;
      for (int j = 0; j < width; ++j) {
        words = Math.multiplyExact(words, mBase);
      }
      mWords = words;
      mMasks = 1 << (width - 1);
      mPlane = Math.multiplyExact(mWords, mMasks);
      mCells = Math.multiplyExact(mPlane, mBase);
      mState = new Z[mPlane];
      // Before seeing a vertical pair sum, no column comparison is strict.
      Arrays.fill(mState, mPlane - mWords, mPlane, Z.ONE);
    }

    private Z step() {
      Z[] equal = new Z[mCells];
      Z[] greater = new Z[mCells];
      Z[] nextEqual = new Z[mCells];
      Z[] nextGreater = new Z[mCells];
      for (int mask = 0; mask < mMasks; ++mask) {
        final int off = mask * mWords;
        for (int row = 0; row < mWords; row += mBase) {
          for (int u = 0; u < mBase; ++u) {
            final Z count = mState[off + row + u];
            if (count != null) {
              final int dest = off + row + u * mPlane;
              Arrays.fill(equal, dest, dest + mBase, count);
            }
          }
        }
      }
      final Z[] e0 = new Z[mBase + 1];
      final Z[] e1 = new Z[mBase + 1];
      final Z[] g1 = new Z[mBase + 1];
      for (int j = 1, stride = 1; j < mWidth; ++j, stride *= mBase) {
        Arrays.fill(nextEqual, null);
        Arrays.fill(nextGreater, null);
        final int bit = 1 << (j - 1);
        final int shift = bit * mWords;
        final int step = stride * mBase;
        final int block = step * mBase;
        for (int mask = 0; mask < mMasks; ++mask) {
          if ((mask & bit) != 0) {
            continue;
          }
          final int off = mask * mWords;
          for (int suffix = 0; suffix < mWords; suffix += block) {
            for (int i = 0; i < step; ++i) {
              final int x = i / stride;
              final int address = off + suffix + i;
              for (int v = 0; v < mBase; ++v) {
                final int src = address + v * step;
                Z g0 = null;
                // Forget u, the old row's preceding digit. A lexicographic
                // comparison can have become strict earlier (g), or still
                // be equal (e); the mask bit is the column comparison.
                for (int u = 0, k = src; u < mBase; ++u, k += mPlane) {
                  e0[u + 1] = add(e0[u], equal[k]);
                  e1[u + 1] = add(e1[u], equal[k + shift]);
                  g0 = add(g0, greater[k]);
                  g1[u + 1] = add(g1[u], greater[k + shift]);
                }
                if (g0 != null || e0[mBase] != null || e1[mBase] != null || g1[mBase] != null) {
                  for (int y = 0, dest = address + v * mPlane; y < mBase; ++y, dest += step) {
                    // In (u,v)/(x,y), the horizontal and vertical sum
                    // differences are respectively h-u and c-u.
                    final int h = x + y - v;
                    final int c = v + y - x;
                    final int belowH = bound(h);
                    final int belowC = bound(c);
                    nextGreater[dest] = add(add(g0, e0[belowH]),
                      add(g1[belowC], e1[Math.min(belowH, belowC)]));
                    if (h >= 0 && h < mBase) {
                      final int k = src + h * mPlane;
                      nextEqual[dest] = add(equal[k], h < c ? equal[k + shift] : null);
                      if (h == c) {
                        nextEqual[dest + shift] = equal[k + shift];
                      }
                    }
                    if (c >= 0 && c < mBase) {
                      final int k = src + c * mPlane + shift;
                      nextGreater[dest + shift] = add(greater[k], c < h ? equal[k] : null);
                    }
                  }
                }
              }
            }
          }
        }
        final Z[] prevEqual = equal;
        final Z[] prevGreater = greater;
        equal = nextEqual;
        greater = nextGreater;
        nextEqual = prevEqual;
        nextGreater = prevGreater;
      }
      Z total = Z.ZERO;
      for (int i = 0; i < mPlane; ++i) {
        Z count = null;
        for (int u = 0, k = i; u < mBase; ++u, k += mPlane) {
          count = add(count, add(equal[k], greater[k]));
        }
        mState[i] = count;
        total = add(total, count);
      }
      return total;
    }
  }

  /**
   * Count rectangles with the given dimensions.
   * @param rows number of rows
   * @param columns number of columns
   * @return the number of ordered rectangles
   */
  public Z get(final int rows, final int columns) {
    final int width = Math.min(rows, columns);
    final int height = Math.max(rows, columns);
    if (width <= 1) {
      return Z.valueOf(mBase).pow(height);
    }
    final List<Z> counts = mCounts.computeIfAbsent(width, k -> new ArrayList<>());
    if (height <= counts.size() + 1) {
      return counts.get(height - 2);
    }
    if (mStrip == null || mStrip.mWidth != width) {
      mStrip = new Strip(width);
    }
    while (mStrip.mHeight < height) {
      final Z result = mStrip.step();
      if (++mStrip.mHeight == counts.size() + 2) {
        counts.add(result);
      }
    }
    return counts.get(height - 2);
  }
}
