package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Counts digit multisets whose sum is the product of the prime digits.
 * @author Gregory Morse
 */
public class PrimeDigitMultisets extends Sequence1 {

  private static final int[] PRIME_DIGITS = {2, 3, 5, 7};
  private static final int[] OTHER_DIGITS = {0, 1, 4, 6, 8, 9};
  private final boolean mZero;
  private int mN = 0;
  private Z[][] mCounts = new Z[0][];

  /**
   * Construct the sequence.
   * @param zero whether zero may occur
   */
  protected PrimeDigitMultisets(final boolean zero) {
    mZero = zero;
  }

  private void prepare() {
    final int n = Math.max(mN, 2 * mCounts.length - 1);
    mCounts = new Z[n + 1][9 * n + 1];
    for (final Z[] row : mCounts) {
      Arrays.fill(row, Z.ZERO);
    }
    mCounts[0][0] = Z.ONE;
    for (final int digit : OTHER_DIGITS) {
      if (digit != 0 || mZero) {
        for (int k = 1; k <= n; ++k) {
          for (int j = digit; j <= 9 * k; ++j) {
            mCounts[k][j] = mCounts[k][j].add(mCounts[k - 1][j - digit]);
          }
        }
      }
    }
  }

  private Z count(final int start, final int length, final int product, final int sum) {
    final int missing = product - sum;
    Z total = missing >= 0 && missing <= 9 * length ? mCounts[length][missing] : Z.ZERO;
    for (int k = start; k < PRIME_DIGITS.length; ++k) {
      final int digit = PRIME_DIGITS[k];
      if (length > 0 && product <= 9 * mN / digit) {
        total = total.add(count(k, length - 1, product * digit, sum + digit));
      }
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      prepare();
    }
    return count(0, mN, 1, 0);
  }
}
