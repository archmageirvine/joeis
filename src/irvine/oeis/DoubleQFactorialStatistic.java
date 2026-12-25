package irvine.oeis;

import irvine.math.z.Z;

/**
 * Coefficient statistics of q-analogs of the even and odd double factorials.
 * @author Gregory Morse
 */
public class DoubleQFactorialStatistic extends Sequence0 {

  /** Statistic of the q-double-factorial polynomial. */
  protected enum Statistic {
    /** Middle coefficient. */
    CENTRAL,
    /** Diagonal coefficient. */
    DIAGONAL,
    /** Sum of squares of all coefficients. */
    SQUARE_SUM
  }

  private final boolean mOdd;
  private final Statistic mStatistic;
  private Z[] mCoefficients = {Z.ONE};
  private int mFactors;
  private int mLimit = 1;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param odd whether the factors are the odd q-integers
   * @param statistic which coefficient statistic to return
   */
  protected DoubleQFactorialStatistic(final boolean odd, final Statistic statistic) {
    mOdd = odd;
    mStatistic = statistic;
  }

  private void update(final int factors, final int limit) {
    if (limit > mLimit) {
      mLimit = Math.max(limit, Math.multiplyExact(mLimit, 2));
      mFactors = 0;
      mCoefficients = new Z[] {Z.ONE};
    }
    while (mFactors < factors) {
      final int width = 2 * ++mFactors - (mOdd ? 1 : 0);
      final Z[] next = new Z[Math.min(mLimit, mCoefficients.length + width - 2) + 1];
      Z total = Z.ZERO;
      for (int k = 0; k < next.length; ++k) {
        if (k < mCoefficients.length) {
          total = total.add(mCoefficients[k]);
        }
        if (k >= width) {
          total = total.subtract(mCoefficients[k - width]);
        }
        next[k] = total;
      }
      mCoefficients = next;
    }
  }

  @Override
  public Z next() {
    ++mN;
    final int factors = mStatistic == Statistic.DIAGONAL && mOdd ? mN + 1 : mN;
    final int degree = Math.multiplyExact(factors, factors - (mOdd ? 1 : 0));
    final int index = mStatistic == Statistic.DIAGONAL ? Math.min(mN, degree - mN) : degree / 2;
    update(factors, index);
    if (mStatistic != Statistic.SQUARE_SUM) {
      return mCoefficients[index];
    }
    Z total = Z.ZERO;
    for (int k = 0; k < (degree + 1) / 2; ++k) {
      total = total.add(mCoefficients[k].square());
    }
    return (degree & 1) == 0 ? total.multiply2().add(mCoefficients[index].square()) : total.multiply2();
  }
}
