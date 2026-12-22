package irvine.oeis.base;

import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Hankel determinants of decimal digit strings of odd length, or the numbers with zero determinant.
 * @author Gregory Morse
 */
public class DigitHankelSequence extends Sequence1 {

  private final boolean mSingular;
  private final long[][] mSmall = new long[4][4];
  private Z mK = Z.ZERO;
  private Z mLimit = Z.TEN;

  /**
   * Construct the sequence, starting with the one-digit numbers including zero.
   * @param singular return the numbers with zero determinant instead of the determinants
   */
  public DigitHankelSequence(final boolean singular) {
    mSingular = singular;
  }

  // Fraction-free elimination. Products of minors of order at most three,
  // with decimal digit entries, fit in a long.
  private long smallDet(final String digits, final int n) {
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < n; ++j) {
        mSmall[i][j] = digits.charAt(i + j) - '0';
      }
    }
    long sign = 1;
    long previous = 1;
    for (int k = 0; k < n - 1; ++k) {
      if (mSmall[k][k] == 0) {
        int pivot = k + 1;
        while (pivot < n && mSmall[pivot][k] == 0) {
          ++pivot;
        }
        if (pivot == n) {
          return 0;
        }
        final long[] row = mSmall[k];
        mSmall[k] = mSmall[pivot];
        mSmall[pivot] = row;
        sign = -sign;
      }
      final long pivot = mSmall[k][k];
      for (int i = k + 1; i < n; ++i) {
        for (int j = k + 1; j < n; ++j) {
          mSmall[i][j] = (pivot * mSmall[i][j] - mSmall[i][k] * mSmall[k][j]) / previous;
        }
      }
      previous = pivot;
    }
    return sign * mSmall[n - 1][n - 1];
  }

  private Z determinant(final Z number) {
    final String digits = number.toString();
    final int n = (digits.length() + 1) / 2;
    if (n <= mSmall.length) {
      return Z.valueOf(smallDet(digits, n));
    }
    final DefaultMatrix<Q> matrix = new DefaultMatrix<>(n, n, Q.ZERO);
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < n; ++j) {
        matrix.set(i, j, Q.valueOf(digits.charAt(i + j) - '0'));
      }
    }
    return new MatrixField<>(n, Rationals.SINGLETON).det(matrix).toZ();
  }

  @Override
  public Z next() {
    while (true) {
      final Z candidate = mK;
      mK = mK.add(1);
      if (mK.equals(mLimit)) {
        mK = mK.multiply(10);
        mLimit = mLimit.multiply(100);
      }
      final Z det = determinant(candidate);
      if (!mSingular) {
        return det;
      }
      if (det.isZero()) {
        return candidate;
      }
    }
  }
}
