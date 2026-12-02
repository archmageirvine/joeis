package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.a000.A000085;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts involutions on n points with displacement at most k.
 * @author Gregory Morse
 */
public class BandedInvolution extends UpperLeftTriangle {

  private final Map<Integer, Strip> mStrips = new HashMap<>();
  private final MemorySequence mUnrestricted = MemorySequence.cachedSequence(new A000085());

  /** Construct the sequence. */
  public BandedInvolution() {
    super(0, 0, 0, -1);
    hasRAM(true);
  }

  private static final class Strip extends MemorySequence {
    private final int mFull;
    private Z[] mCounts;

    private Strip(final int bandwidth) {
      super(0);
      mCounts = new Z[Z.ONE.shiftLeft(bandwidth).intValueExact()];
      mCounts[0] = Z.ONE;
      mFull = 2 * mCounts.length - 1;
    }

    private static void add(final Z[] next, final int mask, final Z count) {
      next[mask] = next[mask] == null ? count : next[mask].add(count);
    }

    @Override
    protected Z computeNext() {
      final Z result = mCounts[0];
      final Z[] next = new Z[mCounts.length];
      for (int mask = 0; mask < mCounts.length; ++mask) {
        final Z count = mCounts[mask];
        if (count != null) {
          // A paired point is already assigned; an unpaired point can stay fixed.
          add(next, mask >>> 1, count);
          if ((mask & 1) == 0) {
            for (int free = mFull ^ (mask | 1); free != 0; free &= free - 1) {
              add(next, (mask | (free & -free)) >>> 1, count);
            }
          }
        }
      }
      // Only configurations with no open pair fit the finite interval.
      mCounts = next;
      return result;
    }
  }

  private Z disjointEnds(final int n, final int k) {
    // Forbidden pairs lie between disjoint ends. The smaller neighbor
    // sets are nested in the larger ones, so count their matchings by size.
    final int rows = n - k - 1;
    final Z[] rook = new Z[rows + 1];
    Arrays.fill(rook, Z.ZERO);
    rook[0] = Z.ONE;
    for (int d = 1; d <= rows; ++d) {
      for (int j = d; j > 0; --j) {
        rook[j] = rook[j].add(rook[j - 1].multiply(d - j + 1));
      }
    }
    Z total = Z.ZERO;
    for (int j = 0; j <= rows; ++j) {
      final Z count = rook[j].multiply(mUnrestricted.a(n - 2 * j));
      total = (j & 1) == 0 ? total.add(count) : total.subtract(count);
    }
    return total;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (k >= n - 1) {
      return mUnrestricted.a(n);
    }
    return n <= 2L * k + 2 ? disjointEnds(n, k) : mStrips.computeIfAbsent(k, Strip::new).a(n);
  }
}
