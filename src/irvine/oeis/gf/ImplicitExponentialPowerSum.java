package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Exponential generating function A determined by a vanishing sum of
 * weighted divided powers of <code>H(j) = B(j) - A</code>, starting at j=1.
 * Each B(j) has constant term one and successive exponential coefficients
 * in ratio <code>j + offset + step*k</code> from index k to k+1.
 * @author Gregory Morse
 */
public class ImplicitExponentialPowerSum extends Sequence0 {

  private final int mOffsetB;
  private final int mStep;
  private final IntFunction<Z> mWeight;
  private final boolean mShift;
  private final List<Z[]> mRows = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param offset shift of the base parameter
   * @param step increment in the coefficient ratio
   * @param weight multiplier of H(j)^j/j!, normalized to one at j=1
   * @param shift include an extra factor x^(j-1) in each term
   */
  public ImplicitExponentialPowerSum(final int offset, final int step, final IntFunction<Z> weight, final boolean shift) {
    mOffsetB = offset;
    mStep = step;
    mWeight = weight;
    mShift = shift;
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    if (n == 0) {
      row[0] = Z.ONE;
    } else {
      final Z[] bin = new Z[n + 1];
      bin[0] = Z.ONE;
      for (int i = 1; i <= n; ++i) {
        bin[i] = bin[i - 1].multiply(n + 1 - i).divide(i);
      }
      // Column zero holds A. Columns j >= 2 hold F = H(j)^j/j!.
      for (int j = 2; j <= n; ++j) {
        if (j == n) {
          row[j] = Z.valueOf(j - 1).pow(j);
        } else {
          // Extract the coefficient of x^n/n! in H F' = j H' F.
          Z sum = Z.ZERO;
          Z b = Z.valueOf(j + mOffsetB);
          for (int k = 1; k <= n - j; ++k) {
            b = b.multiply(j + mOffsetB + (long) k * mStep);
            final Z h = b.subtract(mRows.get(k + 1)[0]);
            sum = sum.add(bin[k].multiply(j).subtract(bin[k + 1]).multiply(h).multiply(mRows.get(n - k)[j]));
          }
          row[j] = sum.divide((long) (n - j) * (j - 1));
        }
      }
      Z a = Z.ONE;
      for (int k = 0; k < n; ++k) {
        a = a.multiply(1 + mOffsetB + (long) k * mStep);
      }
      Z factor = Z.ONE;
      for (int j = 2; j <= (mShift ? (n + 1) / 2 : n); ++j) {
        if (mShift) {
          factor = factor.multiply(n + 2 - j);
        }
        final Z term = mShift ? mRows.get(n + 1 - j)[j] : row[j];
        a = a.add(term.multiply(factor).multiply(mWeight.apply(j)));
      }
      row[0] = a;
    }
    mRows.add(row);
    return row[0];
  }
}
