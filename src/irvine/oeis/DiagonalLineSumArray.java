package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * Counts binary rectangles with prescribed sums along diagonal triples.
 * The two checkerboard colors are independent.
 * @author Gregory Morse
 */
public class DiagonalLineSumArray extends SparseLocalLineSumArray {

  private static final int DENSE_WIDTH = 22;

  private final int mDiagonal;
  private final int mAntidiagonal;
  private final Map<Integer, Strip> mSmallStrips = new HashMap<>();
  private final Map<Integer, Map<Integer, Z>> mLargeValues = new HashMap<>();
  private Strip mLargeStrip;

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param diagonal bit mask of allowed main diagonal sums
   * @param antidiagonal bit mask of allowed antidiagonal sums
   */
  public DiagonalLineSumArray(final int offset, final int row, final int col,
                             final int diagonal, final int antidiagonal) {
    super(offset, row, col, 2, 15, 15, diagonal, antidiagonal);
    mDiagonal = diagonal;
    mAntidiagonal = antidiagonal;
  }

  private static void addCount(final Z[] counts, final int key, final Z n) {
    counts[key] = counts[key] == null ? n : counts[key].add(n);
  }

  private final class Strip extends MemorySequence {
    private final int mWidth;
    private final Z[][] mPairs = new Z[2][];
    private int mHeight;

    private Strip(final int width) {
      super(1);
      mWidth = width;
    }

    private int choices(final int key, final int j, final int phase, final int shift) {
      final int c = 2 * j + phase;
      final int middle = key >>> shift;
      int allowed = 3;
      if (c >= 2) {
        allowed &= mDiagonal >>> ((key >>> (j - 1) & 1) + (middle >>> (j - 1 + phase) & 1));
      }
      if (c + 2 < mWidth) {
        allowed &= mAntidiagonal >>> ((key >>> (j + 1) & 1) + (middle >>> (j + phase) & 1));
      }
      return allowed;
    }

    private Z sweep(final int parity) {
      final int phase = (mHeight - 1 + parity) & 1;
      final int length = (mWidth + 1 - phase) / 2;
      final int firstBit = 1 << length;
      final int mask = firstBit - 1;
      final int shift = length + 1;
      final int pairs = 1 << mWidth;
      final Z[] previous = mPairs[parity];
      Z[] counts = new Z[pairs << 1];
      Z[] next = new Z[counts.length];
      for (int k = 0; k < pairs; ++k) {
        final Z n = previous == null ? Z.ONE : previous[k];
        if (n != null) {
          final int key = (k & mask) | (k & ~mask) << 1;
          final int allowed = choices(key, 0, phase, shift);
          if ((allowed & 1) != 0) {
            counts[key] = n;
          }
          if ((allowed & 2) != 0) {
            counts[key | firstBit] = n;
          }
        }
      }
      // The top bit at j-1 has just served its last triple. Reuse
      // that position for the new entry instead of storing three rows.
      for (int j = 1; j < length; ++j) {
        final int bit = 1 << (j - 1);
        for (int key = 0; key < counts.length; ++key) {
          final Z n = counts[key];
          if (n != null) {
            final int allowed = choices(key, j, phase, shift);
            if ((allowed & 1) != 0) {
              addCount(next, key & ~bit, n);
            }
            if ((allowed & 2) != 0) {
              addCount(next, key | bit, n);
            }
          }
        }
        final Z[] swap = counts;
        counts = next;
        next = swap;
        Arrays.fill(next, null);
      }
      final int nextShift = mWidth - length;
      final Z[] pair = new Z[pairs];
      Z total = Z.ZERO;
      for (int key = 0; key < counts.length; ++key) {
        final Z n = counts[key];
        if (n != null) {
          final int upper = key >>> shift;
          final int lower = (key << 1 & mask) | (key >>> length & 1);
          addCount(pair, upper | lower << nextShift, n);
          total = total.add(n);
        }
      }
      mPairs[parity] = pair;
      return total;
    }

    @Override
    protected Z computeNext() {
      if (++mHeight < 3) {
        return Z.ONE.shiftLeft((long) mWidth * mHeight);
      }
      final Z first = sweep(0);
      return first.multiply(sweep(1));
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    final int height = Math.max(n, k);
    if (width < 3 || width > DENSE_WIDTH) {
      return super.matrixElement(n, k);
    }
    if (width <= 12) {
      return mSmallStrips.computeIfAbsent(width, Strip::new).a(height);
    }
    final Map<Integer, Z> values = mLargeValues.computeIfAbsent(width, w -> new HashMap<>());
    return values.computeIfAbsent(height, h -> {
      if (mLargeStrip == null || mLargeStrip.mWidth != width) {
        mLargeStrip = new Strip(width);
      }
      return mLargeStrip.a(h);
    });
  }
}
