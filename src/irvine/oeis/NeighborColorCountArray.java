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
  private final Map<Integer, Strip> mStrips = new HashMap<>();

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
      if (width > (Long.SIZE - 1) / (mBits + 1)) {
        throw new UnsupportedOperationException("Row profile exceeds representation");
      }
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

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n == 0 || k == 0) {
      return Z.ONE;
    }
    return mStrips.computeIfAbsent(Math.min(n, k), Strip::new).a(Math.max(n, k));
  }
}
