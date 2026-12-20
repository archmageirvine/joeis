package irvine.oeis.a365;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A365926 Number of distinct characteristic polynomials for n X n matrices with entries in {0, 1, ..., n-1}.
 * @author Georg Fischer
 */
public class A365926 extends Sequence0 {

  // Evaluate at 1024. The coefficients below the trace have absolute
  // values at most 54, 216, 284 for n <= 4. Each 2-minor is a difference of
  // products in [0,9]. For k >= 3, a k-minor is bounded by 3^k (k+1)^((k+1)/2) / 2^k by bordering
  // with ones, scaling the entries to [-1,1] and applying Hadamard.
  private static final long X = 1024;
  private final BitSet mSeen = new BitSet();
  private int mN = -1;
  private long[][] mMatrix;
  private long[] mCofactors;

  private long minor(final int row, final int cols) {
    if (row < 0) {
      return 1;
    }
    long det = 0;
    int sign = (row & 1) == 0 ? 1 : -1;
    for (int c = cols; c != 0; c &= c - 1) {
      det += sign * mMatrix[row][Integer.numberOfTrailingZeros(c)] * minor(row - 1, cols ^ Integer.lowestOneBit(c));
      sign = -sign;
    }
    return det;
  }

  private void lastRow(final int col, final long value) {
    if (col == mN - 1) {
      mSeen.set(Math.toIntExact(value + 55 * X * X));
      return;
    }
    for (int k = 0; k < mN; ++k) {
      lastRow(col + 1, value - k * mCofactors[col]);
    }
  }

  private void fill(final int row, final int col, final long leading) {
    if (row == mN - 1) {
      for (int k = 0; k < mN; ++k) {
        final long det = minor(row - 1, ((1 << mN) - 1) ^ (1 << k));
        mCofactors[k] = ((row + k) & 1) == 0 ? det : -det;
      }
      lastRow(0, mMatrix[row][row] * mCofactors[row] - leading);
    } else if (col == mN) {
      fill(row + 1, 0, leading);
    } else if (row == col) {
      fill(row, col + 1, leading);
    } else {
      for (int k = 0; k < mN; ++k) {
        mMatrix[row][col] = -k;
        fill(row, col + 1, leading);
      }
    }
  }

  private void diagonal(final int row, final int min, final int sum, final long leading) {
    if (row == mN) {
      fill(0, 0, leading);
      return;
    }
    for (int k = min; k < mN && k * (mN - row) <= sum; ++k) {
      if (sum - k <= (mN - row - 1) * (mN - 1)) {
        mMatrix[row][row] = X - k;
        diagonal(row + 1, k, sum - k, leading);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mN > 4) {
      throw new UnsupportedOperationException();
    }
    mMatrix = new long[mN][mN];
    mCofactors = new long[mN];
    long count = 0;
    // Simultaneous row and column permutations can sort the diagonal.
    // Different traces cannot collide, so store only the lower coefficients.
    for (int t = 0; t <= mN * (mN - 1); ++t) {
      mSeen.clear();
      diagonal(0, 0, t, (X - t) << (10 * (mN - 1)));
      count += mSeen.cardinality();
    }
    return Z.valueOf(count);
  }
}
