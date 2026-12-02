package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts permutations with up/down partial sums between zero and a bound.
 * @author Gregory Morse
 */
public class BoundedUpDownPermutation extends AbstractSequence {
  private final int mBound;
  private final int mInitialHeight;
  private final Sequence mBelow;
  private int mN = 0;
  private Z[][] mCounts;

  /**
   * Construct the sequence.
   * @param offset first size
   * @param bound maximum partial sum
   * @param initialUp prepend a zero to the permutation before taking differences
   * @param exact require that the bound is attained
   */
  protected BoundedUpDownPermutation(final int offset, final int bound, final boolean initialUp, final boolean exact) {
    super(offset);
    mBound = bound;
    mInitialHeight = initialUp ? 1 : 0;
    mBelow = exact && bound > 0 ? new BoundedUpDownPermutation(offset, bound - 1, initialUp, false) : null;
    for (int n = 0; n < offset; ++n) {
      advance();
    }
  }

  private void advance() {
    final int n = mN++;
    final Z[][] next = new Z[mBound + 1][mN];
    if (n == 0) {
      for (final Z[] row : next) {
        Arrays.fill(row, Z.ZERO);
      }
      if (mInitialHeight <= mBound) {
        next[mInitialHeight][0] = Z.ONE;
      }
    } else {
      // When appending a new last entry of rank r, the old last rank s
      // gives an up step if s < r, and a down step otherwise.
      final Z[][] sums = new Z[mBound + 1][n + 1];
      for (int h = 0; h <= mBound; ++h) {
        sums[h][0] = Z.ZERO;
        for (int r = 0; r < n; ++r) {
          sums[h][r + 1] = sums[h][r].add(mCounts[h][r]);
        }
      }
      for (int h = 0; h <= mBound; ++h) {
        for (int r = 0; r <= n; ++r) {
          final Z up = h > 0 ? sums[h - 1][r] : Z.ZERO;
          final Z down = h < mBound ? sums[h + 1][n].subtract(sums[h + 1][r]) : Z.ZERO;
          next[h][r] = up.add(down);
        }
      }
    }
    mCounts = next;
  }

  @Override
  public Z next() {
    Z total = mN == 0 ? Z.ONE : Z.ZERO;
    if (mCounts != null) {
      for (final Z[] row : mCounts) {
        for (final Z count : row) {
          total = total.add(count);
        }
      }
    }
    advance();
    return mBelow == null ? total : total.subtract(mBelow.next());
  }
}
