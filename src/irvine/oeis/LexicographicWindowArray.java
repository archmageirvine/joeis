package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts arrays with lexicographically ordered rows and columns in each 3 by 3 window.
 * @author Gregory Morse
 */
public class LexicographicWindowArray extends UpperLeftTriangle {

  private final int mAlphabet;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero
   */
  public LexicographicWindowArray(final int offset, final int row, final int col, final int alphabet) {
    super(offset, row, col, -1);
    mAlphabet = alphabet;
    hasRAM(true);
  }

  private void rows(final ArrayList<String> out, final char[] row, final int col, final int low) {
    if (col == row.length) {
      out.add(new String(row));
      return;
    }
    for (int value = low; value < mAlphabet; ++value) {
      row[col] = (char) value;
      rows(out, row, col + 1, value);
    }
  }

  private Z[][] emptyBoundary(final int pairs) {
    final Z[][] counts = new Z[4][pairs];
    for (final Z[] row : counts) {
      Arrays.fill(row, Z.ZERO);
    }
    return counts;
  }

  private Z boundary(final String top) {
    final int pairs = mAlphabet * mAlphabet;
    final int anchor = top.length() - 3;
    Z[][] counts = emptyBoundary(pairs);
    counts[0][0] = Z.ONE;
    for (int c = 0; c < top.length(); ++c) {
      final Z[][] next = emptyBoundary(pairs);
      final int u = top.charAt(c);
      final boolean tied = c > 0 && top.charAt(c - 1) == u;
      for (int flags = 0; flags < 4; ++flags) {
        Z sum = Z.ZERO;
        if (!tied) {
          for (final Z n : counts[flags]) {
            sum = sum.add(n);
          }
        }
        // If the top entries of two adjacent columns are tied, their
        // bottom pairs must increase lexicographically. Sum the
        // preceding pairs by rank instead of testing all pair pairs.
        for (int p = 0; p < pairs; ++p) {
          if (tied) {
            sum = sum.add(counts[flags][p]);
          }
          if (sum.isZero()) {
            continue;
          }
          final int x = p / mAlphabet;
          final int y = p % mAlphabet;
          if ((c <= anchor || (flags & 1) == 0) && x < u
            || (c <= anchor || (flags & 2) == 0) && y < x) {
            continue;
          }
          final int nextFlags = c < anchor ? 0 : flags | (x > u ? 1 : 0) | (y > x ? 2 : 0);
          next[nextFlags][p] = next[nextFlags][p].add(sum);
        }
      }
      counts = next;
    }
    Z total = Z.ZERO;
    for (final Z[] row : counts) {
      for (final Z n : row) {
        total = total.add(n);
      }
    }
    return total;
  }

  private final class Strip {
    private final int[][] mSuccessors;
    private final Z[] mWeights;
    private final Z[] mCounts;
    private final ArrayList<Z> mTotals = new ArrayList<>();

    private Strip(final int width) {
      final int anchor = width - 3;
      final ArrayList<String> rows = new ArrayList<>();
      rows(rows, new char[width], 0, 0);
      final Map<String, Integer> index = new HashMap<>();
      for (int i = 0; i < rows.size(); ++i) {
        index.put(rows.get(i), i);
      }
      mSuccessors = new int[anchor + 1][rows.size()];
      mWeights = new Z[rows.size()];
      mCounts = new Z[rows.size()];
      Arrays.fill(mCounts, Z.ONE);
      for (final int[] step : mSuccessors) {
        Arrays.fill(step, -1);
      }
      for (int i = 0; i < rows.size(); ++i) {
        final String row = rows.get(i);
        mWeights[i] = boundary(row);
        final char[] tail = row.toCharArray();
        for (int c = width - 1; c >= anchor; --c) {
          if (tail[c] + 1 < mAlphabet) {
            ++tail[c];
            Arrays.fill(tail, c + 1, width, tail[c]);
            mSuccessors[0][i] = index.get(new String(tail));
            break;
          }
        }
        for (int c = anchor - 1; c >= 0; --c) {
          if (row.charAt(c) < row.charAt(c + 1)) {
            final char[] next = row.toCharArray();
            ++next[c];
            mSuccessors[anchor - c][i] = index.get(new String(next));
          }
        }
      }
    }

    private Z count(final int height) {
      final int bulk = height - 2;
      while (mTotals.size() < bulk) {
        if (!mTotals.isEmpty()) {
          // Ordered tail triples first, then prefix coordinates from
          // right to left. Each comparable pair is reached uniquely.
          for (final int[] step : mSuccessors) {
            for (int i = 0; i < step.length; ++i) {
              if (step[i] >= 0) {
                mCounts[step[i]] = mCounts[step[i]].add(mCounts[i]);
              }
            }
          }
        }
        Z sum = Z.ZERO;
        for (int i = 0; i < mCounts.length; ++i) {
          sum = sum.add(mCounts[i].multiply(mWeights[i]));
        }
        mTotals.add(sum);
      }
      return mTotals.get(bulk - 1);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    if (width < 3) {
      return Z.valueOf(mAlphabet).pow((long) n * k);
    }
    return mStrips.computeIfAbsent(width, Strip::new).count(Math.max(n, k));
  }
}
