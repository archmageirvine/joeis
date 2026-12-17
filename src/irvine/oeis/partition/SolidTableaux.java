package irvine.oeis.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a000.A000085;

/**
 * Count saturated chains of plane partitions by height.
 * @author Gregory Morse
 */
public class SolidTableaux extends AbstractSequence {

  /** How to select a height. */
  public enum Mode {
    /** Exactly the specified height. */
    EXACT,
    /** At most the specified height. */
    AT_MOST,
    /** At least the specified height. */
    AT_LEAST
  }

  private final int mHeight;
  private final Mode mMode;
  private final List<Z[]> mRows = new ArrayList<>();
  private final A000085 mFlat = new A000085();
  private Map<String, Z> mShapes = new HashMap<>();
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param height fixed height or -1 for a triangle or array or -2 for the central column of even rows
   * @param mode comparison with the given height
   */
  public SolidTableaux(final int offset, final int height, final Mode mode) {
    super(offset);
    mHeight = height;
    mMode = mode;
    mN = offset;
    mRows.add(new Z[] {Z.ONE});
    mShapes.put("", Z.ONE);
  }

  // Rows of positive heights separated by zeros. Keep the three extents
  // in descending order (height, width, depth). Only an axis that has
  // just grown can be out of order.
  private String encode(final int[][] p, final int w, final int d) {
    final int h = p[0][0];
    final boolean transpose = d > w;
    final StringBuilder key = new StringBuilder();
    for (int i = 0; i < Math.min(w, d); ++i) {
      if (Math.max(w, d) > h) {
        // Exchange the longer horizontal axis with the vertical axis.
        int length = 0;
        while ((transpose ? p[length][i] : p[i][length]) != 0) {
          ++length;
        }
        for (int z = 1; length > 0; ++z) {
          while (length > 0 && (transpose ? p[length - 1][i] : p[i][length - 1]) < z) {
            --length;
          }
          if (length > 0) {
            key.append((char) length);
          }
        }
      } else {
        for (int j = 0; (transpose ? p[j][i] : p[i][j]) != 0; ++j) {
          key.append((char) (transpose ? p[j][i] : p[i][j]));
        }
      }
      key.append((char) 0);
    }
    return key.toString();
  }

  private void advance() {
    final int n = mRows.size();
    final int[][] p = new int[n + 1][n + 1];
    final Map<String, Z> next = new HashMap<>();
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    for (final Map.Entry<String, Z> e : mShapes.entrySet()) {
      final String key = e.getKey();
      int d = 0;
      int w = 0;
      int col = 0;
      for (int k = 0; k < key.length(); ++k) {
        final int value = key.charAt(k);
        if (value == 0) {
          w = Math.max(w, col);
          ++d;
          col = 0;
        } else {
          p[d][col++] = value;
        }
      }
      final Z ways = e.getValue();
      for (int i = 0; i <= d; ++i) {
        for (int j = 0; j <= w; ++j) {
          if ((i == 0 || p[i - 1][j] > p[i][j]) && (j == 0 || p[i][j - 1] > p[i][j])) {
            ++p[i][j];
            final int width = Math.max(w, j + 1);
            final int depth = Math.max(d, i + 1);
            final int height = p[0][0];
            // All three dimensions are nondecreasing along a chain.
            if (mHeight < 0 || mMode == Mode.AT_LEAST || Math.min(width, Math.min(depth, height)) <= mHeight) {
              next.merge(encode(p, width, depth), ways, Z::add);
              counts[height] = counts[height].add(ways);
              counts[width] = counts[width].add(ways);
              counts[depth] = counts[depth].add(ways);
            }
            --p[i][j];
          }
          if (p[i][j] == 0) {
            break;
          }
        }
      }
      for (int i = 0; i < d; ++i) {
        Arrays.fill(p[i], 0, w, 0);
      }
    }
    // A permutation of axes preserves all future moves. Each of the
    // three axes has the same marginal distribution in the full census.
    for (int i = 1; i <= n; ++i) {
      counts[i] = counts[i].divide(3);
    }
    mRows.add(counts);
    mShapes = next;
  }

  private Z count(final int n, final int k) {
    if (mMode == Mode.AT_MOST && n > 0 && k <= 1) {
      return k == 0 ? Z.ZERO : mFlat.a(n);
    }
    while (mRows.size() <= n) {
      advance();
    }
    final Z[] counts = mRows.get(n);
    if (mMode == Mode.EXACT) {
      return counts[k];
    }
    Z sum = Z.ZERO;
    for (int i = mMode == Mode.AT_MOST ? 0 : k; i <= (mMode == Mode.AT_MOST ? Math.min(k, n) : n); ++i) {
      sum = sum.add(counts[i]);
    }
    return sum;
  }

  private int mK = 0;

  @Override
  public Z next() {
    if (mHeight == -2) {
      final int n = mN++;
      return count(2 * n, n);
    }
    if (mHeight >= 0) {
      return count(mN++, mHeight);
    }
    if (mK > mN) {
      ++mN;
      mK = 0;
    }
    if (mMode == Mode.AT_MOST) {
      final int n = mK++;
      return count(n, mN - n);
    }
    return count(mN, mK++);
  }
}
