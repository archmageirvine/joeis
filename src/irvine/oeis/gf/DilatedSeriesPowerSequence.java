package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Solve a power-series identity B(x)^p = F(x,B) with B(0)=1.
 * The right side at degree n depends only on coefficients of smaller degree.
 * @author Gregory Morse
 */
public abstract class DilatedSeriesPowerSequence extends AbstractSequence {

  private final int mPower;
  private final int mMaxPower;
  private final List<Z[]> mCoefficients = new ArrayList<>();

  /**
   * Construct the series.
   * @param offset index of its constant coefficient in the output
   * @param power exponent on the left
   * @param maxPower highest power used in the identity
   */
  protected DilatedSeriesPowerSequence(final int offset, final int power, final int maxPower) {
    super(offset);
    mPower = power;
    mMaxPower = maxPower;
  }

  /**
   * Return the requested known coefficient of a power of B.
   * @param n degree
   * @param power exponent
   * @return coefficient
   */
  protected Z coefficient(final int n, final int power) {
    return mCoefficients.get(n)[power - 1];
  }

  /**
   * Return the coefficient of degree n of the right-hand side.
   * @param n degree
   * @return coefficient
   */
  protected abstract Z right(int n);

  @Override
  public Z next() {
    final int n = mCoefficients.size();
    final Z[] row = new Z[mMaxPower];
    if (n == 0) {
      Arrays.fill(row, Z.ONE);
    } else {
      final Z rhs = right(n);
      row[0] = Z.ZERO;
      for (int k = 1; k < row.length; ++k) {
        Z value = row[k - 1];
        for (int i = 1; i < n; ++i) {
          value = value.add(coefficient(i, 1).multiply(coefficient(n - i, k)));
        }
        row[k] = value;
      }
      final Z[] qr = rhs.subtract(row[mPower - 1]).divideAndRemainder(mPower);
      if (!qr[1].isZero()) {
        throw new ArithmeticException("Nonintegral series coefficient");
      }
      for (int k = 0; k < row.length; ++k) {
        row[k] = row[k].add(qr[0].multiply(k + 1));
      }
    }
    mCoefficients.add(row);
    return row[0];
  }
}
