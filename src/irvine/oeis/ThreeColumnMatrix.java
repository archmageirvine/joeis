package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Coefficients of successive powers of a symmetric bounded row polynomial.
 * The coefficients are indexed by the two least of the three column sums.
 * @author Gregory Morse
 */
final class ThreeColumnMatrix {

  private final int mBound;
  private final int mRowSum;
  private final List<int[]> mRows = new ArrayList<>();
  private Z[][] mCoeffs = {{Z.ONE}};
  private int mHeight;

  ThreeColumnMatrix(final int bound, final int rowSum) {
    mBound = bound;
    mRowSum = rowSum;
    for (int a = 0; a <= Math.min(rowSum, bound); ++a) {
      for (int b = Math.max(0, rowSum - a - bound); b <= Math.min(rowSum - a, bound); ++b) {
        mRows.add(new int[] {a, b, rowSum - a - b});
      }
    }
  }

  private Z coefficient(final int a, final int b, final int c, final int limit) {
    if (a < 0 || b < 0 || c < 0 || a > limit || b > limit || c > limit) {
      return null;
    }
    final int least = Math.min(a, Math.min(b, c));
    final int most = Math.max(a, Math.max(b, c));
    return mCoeffs[least][a + b + c - least - most];
  }

  private void advance() {
    final int limit = Math.multiplyExact(mHeight, mBound);
    final int total = Math.multiplyExact(++mHeight, mRowSum);
    final int nextLimit = Math.multiplyExact(mHeight, mBound);
    final Z[][] next = new Z[total / 3 + 1][];
    for (int a = Math.max(0, total - 2 * nextLimit); a < next.length; ++a) {
      next[a] = new Z[(total - a) / 2 + 1];
      for (int b = Math.max(a, total - a - nextLimit); b < next[a].length; ++b) {
        final int c = total - a - b;
        Z sum = null;
        // The last row is ordered because the column labels are distinct.
        // Only the coefficient of the preceding rows is symmetric.
        for (final int[] row : mRows) {
          final Z value = coefficient(a - row[0], b - row[1], c - row[2], limit);
          if (value != null) {
            sum = sum == null ? value : sum.add(value);
          }
        }
        next[a][b] = sum;
      }
    }
    mCoeffs = next;
  }

  Z count(final int height, final int columnSum) {
    if (height < mHeight) {
      mHeight = 0;
      mCoeffs = new Z[][] {{Z.ONE}};
    }
    while (mHeight < height) {
      advance();
    }
    final Z value = mCoeffs[columnSum][columnSum];
    return value == null ? Z.ZERO : value;
  }
}
