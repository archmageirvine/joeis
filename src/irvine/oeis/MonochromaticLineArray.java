package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Color partitions of (n+2) X (k+2) boards with a prescribed number
 * of monochromatic lines in each 3 X 3 window.
 * @author Gregory Morse
 */
public class MonochromaticLineArray extends UpperLeftTriangle {

  private final int mColors;
  private final boolean mBoth;
  private final int mMin;
  private final int mMax;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array.
   * @param colors maximum number of colors
   * @param both include the antidiagonal as well as the main diagonal
   * @param min minimum number of lines
   * @param max maximum number of lines
   */
  public MonochromaticLineArray(final int colors, final boolean both, final int min, final int max) {
    super(1, 1, 1, -1);
    mColors = colors;
    mBoth = both;
    mMin = min;
    mMax = max;
    hasRAM(true);
  }

  private final class Strip {
    private final int mWidth;
    private final char[] mBoard;
    private final char[] mNames = new char[mColors + 1];
    private final char[] mKey;
    private final List<Z> mTotals = new ArrayList<>();
    private final Map<String, Integer> mIds = new HashMap<>();
    private final List<String> mStates = new ArrayList<>();
    private final List<int[]> mEdges = new ArrayList<>();
    private int[] mBuffer = new int[16];
    private int mSize;
    private Z[] mCounts;

    private Strip(final int width) {
      mWidth = width;
      mBoard = new char[3 * width];
      mKey = new char[2 * width + 1];
      // The first two rows are unrestricted, in order of first appearance.
      extend(width, 0);
      mCounts = new Z[mStates.size()];
      Arrays.fill(mCounts, Z.ONE);
    }

    private int line(final int p, final int d) {
      return mBoard[p] == mBoard[p + d] && mBoard[p] == mBoard[p + 2 * d] ? 1 : 0;
    }

    private boolean valid(final int p) {
      int lines = line(p, mWidth + 1);
      if (mBoth) {
        lines += line(p + 2, mWidth - 1);
      }
      for (int j = 0; j < 3; ++j) {
        lines += line(p + j, mWidth) + line(p + j * mWidth, 1);
      }
      return lines >= mMin && lines <= mMax;
    }

    // Only equality within the last two rows matters, but colors that
    // have left the frontier are still available for reuse.
    private int state(final int used) {
      Arrays.fill(mNames, (char) 0);
      char next = 0;
      for (int k = 0; k < 2 * mWidth; ++k) {
        final char c = mBoard[mWidth + k];
        if (mNames[c] == 0) {
          mNames[c] = ++next;
        }
        mKey[k] = mNames[c];
      }
      mKey[2 * mWidth] = (char) used;
      return mIds.computeIfAbsent(new String(mKey), s -> {
        mStates.add(s);
        mEdges.add(null);
        return mStates.size() - 1;
      });
    }

    private void extend(final int p, final int used) {
      if (p == mBoard.length) {
        if (mSize == mBuffer.length) {
          mBuffer = Arrays.copyOf(mBuffer, 2 * mSize);
        }
        mBuffer[mSize++] = state(used);
        return;
      }
      for (char c = 1; c <= Math.min(used + 1, mColors); ++c) {
        mBoard[p] = c;
        if (mCounts == null || p < 2 * mWidth + 2 || valid(p - 2 * mWidth - 2)) {
          extend(p + 1, Math.max(c, used));
        }
      }
    }

    private int[] edges(final int i) {
      if (mEdges.get(i) == null) {
        final String s = mStates.get(i);
        s.getChars(0, 2 * mWidth, mBoard, 0);
        mSize = 0;
        extend(2 * mWidth, s.charAt(2 * mWidth));
        mEdges.set(i, Arrays.copyOf(mBuffer, mSize));
      }
      return mEdges.get(i);
    }

    private Z count(final int n) {
      while (mTotals.size() < n) {
        Z[] next = new Z[mStates.size()];
        for (int i = 0; i < mCounts.length; ++i) {
          final Z count = mCounts[i];
          if (count != null) {
            final int[] edges = edges(i);
            if (next.length < mStates.size()) {
              next = Arrays.copyOf(next, 2 * mStates.size());
            }
            for (final int j : edges) {
              next[j] = next[j] == null ? count : next[j].add(count);
            }
          }
        }
        Z sum = Z.ZERO;
        for (final Z v : next) {
          if (v != null) {
            sum = sum.add(v);
          }
        }
        mTotals.add(sum);
        mCounts = next;
      }
      return mTotals.get(n - 1);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // Transposition preserves the allowed lines and permutes color orbits.
    return mStrips.computeIfAbsent(Math.min(n, k) + 2, Strip::new).count(Math.max(n, k));
  }
}
