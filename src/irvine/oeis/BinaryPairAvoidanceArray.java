package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts binary rectangles avoiding two triples that differ in one bit.
 * @author Gregory Morse
 */
public class BinaryPairAvoidanceArray extends UpperLeftTriangle {

  private final int mGap;
  private final boolean mDiagonal;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array with both actual dimensions starting at 3.
   * @param gap 1 for 000 and 001; 2 for 000 and 010
   * @param diagonal also check northwest to southeast diagonals
   */
  public BinaryPairAvoidanceArray(final int gap, final boolean diagonal) {
    super(1, 1, 1, -1);
    if (gap != 1 && gap != 2) {
      throw new IllegalArgumentException("Expected gap 1 or 2");
    }
    mGap = gap;
    mDiagonal = diagonal;
    hasRAM(true);
  }

  private static final class Strip extends MemorySequence {
    private final int mFull;
    private final int[] mAllowed;
    private Z[] mPrevious;

    private Strip(final int width, final boolean diagonal) {
      super(0);
      if (width >= Integer.SIZE - 1) {
        throw new UnsupportedOperationException("Row exceeds mask range");
      }
      mFull = (1 << width) - 1;
      mAllowed = new int[mFull + 1];
      for (int row = 0; row <= mFull; ++row) {
        final int forbidden = row | (diagonal ? row >>> 1 : 0);
        mAllowed[row] = (row & (row >>> 1)) == 0 ? mFull ^ forbidden : -1;
      }
    }

    @Override
    protected Z computeNext() {
      if (mPrevious == null) {
        mPrevious = new Z[mFull + 1];
        Arrays.fill(mPrevious, Z.ZERO);
        mPrevious[0] = Z.ONE;
        return Z.ONE;
      }
      // Sum the previous counts over all submasks of each allowed row mask.
      final Z[] sums = mPrevious.clone();
      for (int bit = 1; bit <= mFull; bit <<= 1) {
        for (int row = bit; row <= mFull; ++row) {
          if ((row & bit) != 0) {
            sums[row] = sums[row].add(sums[row ^ bit]);
          }
        }
      }
      Z total = Z.ZERO;
      for (int row = 0; row <= mFull; ++row) {
        mPrevious[row] = mAllowed[row] < 0 ? Z.ZERO : sums[mAllowed[row]];
        total = total.add(mPrevious[row]);
      }
      return total;
    }
  }

  private static final class Layer {
    private final Z[] mCounts;
    private final int[] mMasks;
    private int mSize;

    private Layer(final int width) {
      mCounts = new Z[1 << width];
      mMasks = new int[mCounts.length];
    }

    private void add(final int mask, final Z count) {
      final Z value = mCounts[mask];
      if (value == null) {
        mMasks[mSize++] = mask;
        mCounts[mask] = count;
      } else {
        mCounts[mask] = value.add(count);
      }
    }
  }

  // For large rook grids, use a moving cut and visit only reachable masks.
  // At column c the mask contains this row to its left and the last row
  // from c onward, so only the bit above and the bit on the left matter.
  static Z rookCount(final int rows, final int width) {
    if (width >= Integer.SIZE - 1) {
      throw new UnsupportedOperationException("Row exceeds mask range");
    }
    Layer layer = new Layer(width);
    Layer next = new Layer(width);
    layer.add(0, Z.ONE);
    for (int row = 0; row < rows; ++row) {
      for (int col = 0; col < width; ++col) {
        final int bit = 1 << col;
        final int blocked = bit | (bit >>> 1);
        for (int i = 0; i < layer.mSize; ++i) {
          final int mask = layer.mMasks[i];
          final Z count = layer.mCounts[mask];
          final int skip = mask & ~bit;
          next.add(skip, count);
          if ((mask & blocked) == 0) {
            next.add(skip | bit, count);
          }
          layer.mCounts[mask] = null;
        }
        layer.mSize = 0;
        final Layer old = layer;
        layer = next;
        next = old;
      }
    }
    Z total = Z.ZERO;
    for (int i = 0; i < layer.mSize; ++i) {
      total = total.add(layer.mCounts[layer.mMasks[i]]);
    }
    return total;
  }

  private Z independentCount(final int n, final int k) {
    final int width = Math.min(n, k);
    final int rows = Math.max(n, k);
    if (!mDiagonal && width >= 15) {
      return rookCount(rows, width);
    }
    return mStrips.computeIfAbsent(width, w -> new Strip(w, mDiagonal)).a(rows);
  }

  Z count(final int n, final int k) {
    if (mGap == 1) {
      if (n == 0 || k == 0) {
        return Z.ONE;
      }
      // The last row and column cannot be the second endpoint of a
      // checked pair in their entering direction. They split off as
      // paths, together with the isolated corner.
      return independentCount(n - 1, k - 1).multiply(Functions.FIBONACCI.z(n + 1))
        .multiply(Functions.FIBONACCI.z(k + 1)).multiply2();
    }
    // Endpoints at distance two always belong to the same parity class.
    final int r = n / 2;
    final int c = k / 2;
    return independentCount(r, c).multiply(independentCount(n - r, c))
      .multiply(independentCount(r, k - c)).multiply(independentCount(n - r, k - c));
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return count(n + 2, k + 2);
  }
}
