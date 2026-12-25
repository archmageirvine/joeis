package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Coefficients of products of linear factors with power weights.
 * @author Gregory Morse
 */
public class PowerElementaryCoefficients extends BaseTriangle {
  private final List<Z[]> mCoefficients = new ArrayList<>(List.<Z[]>of(new Z[] {Z.ONE}));
  private final int mPower;

  /**
   * Choose the exponent of the weights.
   * @param power exponent of the weights
   */
  protected PowerElementaryCoefficients(final int power) {
    mPower = power;
  }

  // Store coefficients in descending degree order, so fixed deficits need bounded memory.
  private static void advance(final Z[] row, final Z weight) {
    for (int j = row.length - 1; j > 0; --j) {
      row[j] = row[j].multiply(weight).add(row[j - 1]);
    }
    row[0] = row[0].multiply(weight);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    while (mCoefficients.size() <= n) {
      final int row = mCoefficients.size();
      final Z[] next = Arrays.copyOf(mCoefficients.get(row - 1), row + 1);
      next[row] = Z.ZERO;
      advance(next, Z.valueOf(row).pow(mPower));
      mCoefficients.add(next);
    }
    return mCoefficients.get(n)[n - k];
  }

  /**
   * Select the coefficient at a fixed distance below the highest degree.
   * @param power exponent of the weights
   * @param deficit distance below the highest degree
   * @return scalar sequence of coefficients
   */
  public static Sequence column(final int power, final int deficit) {
    return new Sequence0() {
      private final Z[] mCoefficients = new Z[deficit + 1];
      private long mN = -1;

      @Override
      public Z next() {
        if (++mN == 0) {
          Arrays.fill(mCoefficients, Z.ZERO);
          mCoefficients[0] = Z.ONE;
        } else {
          advance(mCoefficients, Z.valueOf(mN).pow(power));
        }
        return mCoefficients[deficit];
      }
    };
  }
}
