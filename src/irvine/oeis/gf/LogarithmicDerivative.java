package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Coefficients of x F'(x) / F(x) for a series with constant term one.
 * @author Gregory Morse
 */
public class LogarithmicDerivative extends Sequence1 {

  private final List<Z> mF = new ArrayList<>();
  private final List<Z> mA = new ArrayList<>();
  private final BiFunction<Integer, Z, Z> mCoefficient;
  private final int mDivisor;

  /**
   * Construct the series.
   * @param divisor divide the result by this constant
   * @param coefficient coefficient of F at n given n and the convolution of
   * the previous positive-degree coefficients of F and x F'/F
   */
  protected LogarithmicDerivative(final int divisor, final BiFunction<Integer, Z, Z> coefficient) {
    mDivisor = divisor;
    mCoefficient = coefficient;
    mF.add(Z.ONE);
    mA.add(Z.ZERO);
  }

  /**
   * Construct the implicit series with F(n) = c n a(n)/(c n^2 - 1) for n &gt; 1.
   * @param c parameter
   */
  protected LogarithmicDerivative(final int c) {
    this(1, (n, sum) -> n == 1 ? Z.ONE : sum.multiply((long) c * n));
  }

  /**
   * Pair the positive and negative indices of a bilateral square series.
   * @param base square of the theta parameter
   * @param negate use the negative logarithm
   */
  protected LogarithmicDerivative(final int base, final boolean negate) {
    this(negate ? -1 : 1, (n, sum) -> {
      final int k = Functions.SQRT.i(n);
      if (k * k != n) {
        return Z.ZERO;
      }
      final Z b = Z.valueOf(base);
      final Z term = b.pow((n - k) / 2).multiply(b.pow(k).add(1));
      return (k & 1) == 0 ? term : term.negate();
    });
  }

  @Override
  public Z next() {
    final int n = mF.size();
    Z sum = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      if (!mF.get(j).isZero()) {
        sum = sum.add(mF.get(j).multiply(mA.get(n - j)));
      }
    }
    final Z f = mCoefficient.apply(n, sum);
    mF.add(f);
    final Z a = f.multiply(n).subtract(sum);
    mA.add(a);
    final Z[] qr = a.divideAndRemainder(Z.valueOf(mDivisor));
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral logarithmic coefficient");
    }
    return qr[0];
  }
}
