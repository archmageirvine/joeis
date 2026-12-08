package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.array.DynamicLongArray;

/**
 * Counts arrays in which every cell x has exactly x orthogonal neighbors of color target[x].
 * @author Gregory Morse
 */
public class NeighborColorCountArray extends UpperLeftTriangle {

  private final int[] mTarget;
  private final int mBits;
  private final int mDigitMask;
  private final Map<Integer, MemorySequence> mStrips = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param target color counted at each cell value, starting with zero
   */
  public NeighborColorCountArray(final int offset, final int row, final int col, final int... target) {
    super(offset, row, col, -1);
    mTarget = target.clone();
    mBits = Integer.SIZE - Integer.numberOfLeadingZeros(target.length - 1);
    mDigitMask = (1 << mBits) - 1;
    hasRAM(true);
  }

  private int color(final long row, final int col) {
    return (int) (row >>> (mBits * col)) & mDigitMask;
  }

  // Future rows need just the colors in this row and the number of matches
  // required below each cell. Reversing their order preserves the rectangular rule.
  private long profile(final long row, final long needs, final int width, final int needBits) {
    long reverse = 0;
    long reversedNeeds = 0;
    final int mask = (1 << needBits) - 1;
    for (int c = 0; c < width; ++c) {
      reverse = (reverse << mBits) | color(row, c);
      reversedNeeds = (reversedNeeds << needBits) | (needs >>> (needBits * c) & mask);
    }
    return Math.min(row | (needs << (mBits * width)), reverse | (reversedNeeds << (mBits * width)));
  }

  private static Z bottomCount(final Map<Long, Z> profiles, final int shift) {
    Z total = Z.ZERO;
    for (final Map.Entry<Long, Z> e : profiles.entrySet()) {
      if (e.getKey() >>> shift == 0) {
        total = total.add(e.getValue());
      }
    }
    return total;
  }

  private final class Strip extends MemorySequence {
    private final int mWidth;
    private final int mShift;
    private final long mRowMask;
    private final Map<Long, long[]> mFollowers = new HashMap<>();
    private Map<Long, Z> mRows;

    private Strip(final int width) {
      super(1);
      mWidth = width;
      mShift = mBits * width;
      mRowMask = (1L << mShift) - 1;
    }

    private int needed(final long row, final long above, final int col, final int right) {
      final int x = color(row, col);
      final int wanted = mTarget[x];
      return x - (col > 0 && color(row, col - 1) == wanted ? 1 : 0)
        - (above >= 0 && color(above, col) == wanted ? 1 : 0)
        - (right == wanted ? 1 : 0);
    }

    private int extend(final DynamicLongArray out, final int len, final long above, final long required,
                       final long row, final long needs, final int col) {
      if (col == mWidth) {
        final int last = needed(row, above, col - 1, -1);
        if (last == 0 || last == 1) {
          out.set(len, profile(row, needs | ((long) last << (col - 1)), mWidth, 1));
          return len + 1;
        }
        return len;
      }
      final int upper = above < 0 ? -1 : color(above, col);
      final int match = upper < 0 ? -1 : mTarget[upper];
      final boolean requiredHere = (required & (1L << col)) != 0;
      final int horizontal = (col > 0 ? 1 : 0) + (col + 1 < mWidth ? 1 : 0);
      int n = len;
      for (int x = 0; x < mTarget.length; ++x) {
        if ((upper < 0 || (x == match) == requiredHere)
          && x <= horizontal + 1 + (upper == mTarget[x] ? 1 : 0)) {
          final int previous = col == 0 ? 0 : needed(row, above, col - 1, x);
          if (previous == 0 || previous == 1) {
            final long newNeeds = col == 0 ? 0 : needs | ((long) previous << (col - 1));
            n = extend(out, n, above, required, row | ((long) x << (mBits * col)), newNeeds, col + 1);
          }
        }
      }
      return n;
    }

    @Override
    protected Z computeNext() {
      final DynamicLongArray scratch = new DynamicLongArray();
      final Map<Long, Z> next = new HashMap<>();
      if (mRows == null) {
        final int n = extend(scratch, 0, -1, 0, 0, 0, 0);
        for (int j = 0; j < n; ++j) {
          next.merge(scratch.get(j), Z.ONE, Z::add);
        }
      } else {
        for (final Map.Entry<Long, Z> e : mRows.entrySet()) {
          final long key = e.getKey();
          long[] edges = mFollowers.get(key);
          if (edges == null) {
            final int len = extend(scratch, 0, key & mRowMask, key >>> mShift, 0, 0, 0);
            edges = new long[len];
            for (int j = 0; j < len; ++j) {
              edges[j] = scratch.get(j);
            }
            mFollowers.put(key, edges);
          }
          for (final long to : edges) {
            next.merge(to, e.getValue(), Z::add);
          }
        }
      }
      mRows = next;
      return bottomCount(next, mShift);
    }
  }

  private final class WideStrip extends MemorySequence {
    private final char[] mRow;
    private Map<String, Z> mRows;

    private WideStrip(final int width) {
      super(1);
      mRow = new char[width];
    }

    private int needed(final String above, final int col, final int right) {
      final int x = mRow[col] >>> 1;
      final int wanted = mTarget[x];
      return x - (col > 0 && mRow[col - 1] >>> 1 == wanted ? 1 : 0)
        - (above != null && above.charAt(col) >>> 1 == wanted ? 1 : 0)
        - (right == wanted ? 1 : 0);
    }

    private void extend(final Map<String, Z> next, final String above, final Z weight, final int col) {
      if (col == mRow.length) {
        final int last = needed(above, col - 1, -1);
        if (last == 0 || last == 1) {
          mRow[col - 1] = (char) (mRow[col - 1] & ~1 | last);
          next.merge(new String(mRow), weight, Z::add);
        }
        return;
      }
      final int upper = above == null ? -1 : above.charAt(col) >>> 1;
      final int horizontal = (col > 0 ? 1 : 0) + (col + 1 < mRow.length ? 1 : 0);
      for (int x = 0; x < mTarget.length && x <= horizontal + 2; ++x) {
        if ((upper < 0 || (x == mTarget[upper]) == ((above.charAt(col) & 1) != 0))
          && x <= horizontal + 1 + (upper == mTarget[x] ? 1 : 0)) {
          final int previous = col == 0 ? 0 : needed(above, col - 1, x);
          if (previous == 0 || previous == 1) {
            if (col > 0) {
              mRow[col - 1] = (char) (mRow[col - 1] & ~1 | previous);
            }
            mRow[col] = (char) (x << 1);
            extend(next, above, weight, col + 1);
          }
        }
      }
    }

    @Override
    protected Z computeNext() {
      final Map<String, Z> next = new HashMap<>();
      if (mRows == null) {
        extend(next, null, Z.ONE, 0);
      } else {
        mRows.forEach((key, weight) -> extend(next, key, weight, 0));
      }
      mRows = next;
      Z total = Z.ZERO;
      for (final Map.Entry<String, Z> e : next.entrySet()) {
        final String row = e.getKey();
        int c = 0;
        while (c < mRow.length && (row.charAt(c) & 1) == 0) {
          ++c;
        }
        if (c == mRow.length) {
          total = total.add(e.getValue());
        }
      }
      return total;
    }
  }

  private MemorySequence strip(final int width) {
    // Keep the compact representation whenever it fits. The same row invariant
    // works with separate slots at arbitrary width.
    return width <= (Long.SIZE - 1) / (mBits + 1) ? new Strip(width) : wideStrip(width);
  }

  MemorySequence wideStrip(final int width) {
    return new WideStrip(width);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n == 0 || k == 0) {
      return Z.ONE;
    }
    return mStrips.computeIfAbsent(Math.min(n, k), this::strip).a(Math.max(n, k));
  }
}
