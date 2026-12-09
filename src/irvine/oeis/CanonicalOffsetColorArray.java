package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Proper three-colorings of an offset graph on a rectangle, up to color renaming.
 * @author Gregory Morse
 */
public class CanonicalOffsetColorArray extends UpperLeftTriangle {

  private static final int COLORS = 3;
  private final int[][] mOffsets;
  private final Map<Integer, ColorStrip> mForward = new HashMap<>();
  private final Map<Integer, ColorStrip> mTransposed = new HashMap<>();

  /**
   * Construct the array of rectangle color counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param offsets displacements along which two colors must differ
   */
  public CanonicalOffsetColorArray(final int offset, final int row, final int col, final int[]... offsets) {
    super(offset, row, col, -1);
    for (final int[] step : offsets) {
      if (step.length != 2 || step[0] == 0 && step[1] == 0) {
        throw new IllegalArgumentException("Expected a nonzero two-dimensional displacement");
      }
    }
    mOffsets = offsets;
    hasRAM(true);
  }

  private interface ColorStrip {
    Z count(int height);
  }

  private ColorStrip strip(final int width, final boolean transpose) {
    final int[][] previous = new int[mOffsets.length][2];
    long span = 0;
    for (int i = 0; i < mOffsets.length; ++i) {
      int dr = mOffsets[i][transpose ? 1 : 0];
      int dc = mOffsets[i][transpose ? 0 : 1];
      if (dr > 0 || dr == 0 && dc > 0) {
        dr = -dr;
        dc = -dc;
      }
      previous[i][0] = dr;
      previous[i][1] = dc;
      if (Math.abs((long) dc) < width) {
        span = Math.max(span, -(long) dr * width - dc);
      }
    }
    return span <= 21 ? new Packed(width, (int) span, previous) : new Strip(width, previous);
  }

  private static final class Packed implements ColorStrip {
    private final int mWidth;
    private final int mSpan;
    private final long mMask;
    private final long[] mFuture;
    private final long mFirstEdgeHeight;
    private final ArrayList<Z> mTotals = new ArrayList<>();
    private int mRows = 0;
    private Map<Long, Z> mCounts = Map.of(0L, Z.ONE);

    private Packed(final int width, final int span, final int[][] previous) {
      mWidth = width;
      mSpan = span;
      mMask = (1L << span) - 1;
      mFuture = new long[width];
      long firstEdge = Long.MAX_VALUE;
      for (final int[] step : previous) {
        final int dr = step[0];
        final int dc = step[1];
        if (Math.abs((long) dc) < width) {
          firstEdge = Math.min(firstEdge, 1L - dr);
          final int shift = -dr * width - dc;
          for (int col = 0; col < width; ++col) {
            if (col - dc >= 0 && col - dc < width) {
              mFuture[col] |= 1L << shift;
            }
          }
        }
      }
      mFirstEdgeHeight = firstEdge;
    }

    private long canonical(final long a, final long b, final long c) {
      final long lo = Math.min(a, Math.min(b, c));
      final long hi = Math.max(a, Math.max(b, c));
      final long mid = a ^ b ^ c ^ lo ^ hi;
      return lo | mid << mSpan | hi << (2 * mSpan);
    }

    private void add(final Map<Long, Z> next, final long a, final long b, final long c,
                     final long required, final Z count) {
      if ((a & b & c & required) == 0) {
        next.merge(canonical(a >>> 1, b >>> 1, c >>> 1), count, Z::add);
      }
    }

    private void advanceCell(final int column, final long required) {
      final long forward = mFuture[column];
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        final long key = e.getKey();
        final long a = key & mMask;
        final long b = (key >>> mSpan) & mMask;
        final long c = key >>> (2 * mSpan);
        final Z count = e.getValue();
        if ((a & 1) == 0) {
          add(next, a | forward, b, c, required, count);
        }
        if ((b & 1) == 0) {
          add(next, a, b | forward, c, required, count);
        }
        if ((c & 1) == 0) {
          add(next, a, b, c | forward, required, count);
        }
      }
      mCounts = next;
    }

    @Override
    public Z count(final int height) {
      if (mSpan == 0) {
        return Z.THREE.pow((long) height * mWidth).add(Z.THREE).divide(6);
      }
      while (mRows < height) {
        final long requiredEnd = (long) Math.max(mWidth, mRows + 1) * mWidth;
        final long rowStart = (long) mRows * mWidth;
        for (int j = 0; j < mWidth; ++j) {
          final int length = (int) Math.min(mSpan + 1, requiredEnd - rowStart - j);
          advanceCell(j, (1L << length) - 1);
        }
        if (++mRows >= mWidth) {
          Z sum = mRows >= mFirstEdgeHeight ? Z.ZERO : Z.THREE;
          for (final Z value : mCounts.values()) {
            sum = sum.add(value);
          }
          mTotals.add(sum.divide(6));
        }
      }
      return mTotals.get(height - mWidth);
    }
  }

  private static final class Strip implements ColorStrip {
    private final int mWidth;
    private final int[][] mPrevious;
    private final long[] mLifetime;
    private final ArrayList<Z> mTotals = new ArrayList<>();
    private long[] mActive = new long[0];
    private Map<String, Z> mCounts = Map.of("", Z.ONE);
    private boolean mHasEdge = false;

    private Strip(final int width, final int[][] previous) {
      mWidth = width;
      mPrevious = previous;
      mLifetime = new long[width];
      for (final int[] step : previous) {
        final int dr = step[0];
        final int dc = step[1];
        final long gap = -(long) dr * width - dc;
        for (int c = 0; c < width; ++c) {
          if (c - dc >= 0 && c - dc < width) {
            mLifetime[c] = Math.max(mLifetime[c], gap);
          }
        }
      }
    }

    private void extend(final Map<String, Z> next, final String state, final Z count, final int[] neighbors,
                        final int[] kept, final boolean keepNew) {
      int blocked = 0;
      for (final int n : neighbors) {
        blocked |= 1 << state.charAt(n);
      }
      final int[] names = {-1, -1, -1};
      final char[] profile = new char[kept.length + (keepNew ? 1 : 0)];
      int retainedColors = 0;
      for (int k = 0; k < kept.length; ++k) {
        final int old = state.charAt(kept[k]);
        if (names[old] < 0) {
          names[old] = retainedColors++;
        }
        profile[k] = (char) names[old];
      }
      if (!keepNew) {
        final int ways = COLORS - Integer.bitCount(blocked);
        if (ways > 0) {
          next.merge(new String(profile), count.multiply(ways), Z::add);
        }
        return;
      }
      int lost = 0;
      for (int color = 0; color < COLORS; ++color) {
        if ((blocked & (1 << color)) == 0) {
          if (names[color] < 0) {
            ++lost;
          } else {
            profile[kept.length] = (char) names[color];
            next.merge(new String(profile), count, Z::add);
          }
        }
      }
      if (lost > 0) {
        profile[kept.length] = (char) retainedColors;
        next.merge(new String(profile), count.multiply(lost), Z::add);
      }
    }

    private void advanceCell(final long position, final int column) {
      final int[] neighbors = new int[mPrevious.length];
      int degree = 0;
      for (final int[] step : mPrevious) {
        if (column + step[1] >= 0 && column + step[1] < mWidth) {
          final long previous = position + (long) step[0] * mWidth + step[1];
          if (previous >= 0) {
            final int index = Arrays.binarySearch(mActive, previous);
            if (index < 0) {
              throw new IllegalStateException("A previous neighbor is no longer active");
            }
            neighbors[degree++] = index;
          }
        }
      }
      mHasEdge |= degree > 0;
      final boolean keepNew = mLifetime[column] > 0;
      final int[] retained = new int[mActive.length];
      final long[] positions = new long[mActive.length + (keepNew ? 1 : 0)];
      int size = 0;
      for (int i = 0; i < mActive.length; ++i) {
        final long old = mActive[i];
        if (position - old < mLifetime[(int) (old % mWidth)]) {
          retained[size] = i;
          positions[size++] = old;
        }
      }
      if (keepNew) {
        positions[size] = position;
      }
      final int[] surviving = Arrays.copyOf(retained, size);
      final int[] adjacent = Arrays.copyOf(neighbors, degree);
      final Map<String, Z> next = new HashMap<>();
      for (final Map.Entry<String, Z> e : mCounts.entrySet()) {
        extend(next, e.getKey(), e.getValue(), adjacent, surviving, keepNew);
      }
      mCounts = next;
      mActive = Arrays.copyOf(positions, size + (keepNew ? 1 : 0));
    }

    @Override
    public Z count(final int height) {
      while (mTotals.size() < height) {
        final long first = (long) mTotals.size() * mWidth;
        for (int j = 0; j < mWidth; ++j) {
          advanceCell(first + j, j);
        }
        Z sum = mHasEdge ? Z.ZERO : Z.THREE;
        for (final Z value : mCounts.values()) {
          sum = sum.add(value);
        }
        // The three transpositions fix one color each; the two 3-cycles fix none.
        mTotals.add(sum.divide(6));
      }
      return mTotals.get(height - 1);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n == 0 || k == 0) {
      return Z.ONE;
    }
    final boolean transpose = n < k;
    return (transpose ? mTransposed : mForward)
      .computeIfAbsent(Math.min(n, k), w -> strip(w, transpose)).count(Math.max(n, k));
  }
}
