package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Logarithmic coefficients of the exponential series with terms
 * Product_{k=1..n} (1 + k^r).
 * @author Gregory Morse
 */
public class LogarithmicFactorialProduct extends Sequence1 {

  private final int mPower;
  private final List<Z> mF = new ArrayList<>();
  private final List<Z> mDerivative = new ArrayList<>();

  /**
   * Construct the series.
   * @param power exponent r
   */
  protected LogarithmicFactorialProduct(final int power) {
    mPower = power;
    mF.add(Z.ONE);
  }

  @Override
  public Z next() {
    final int n = mF.size();
    Z t = mF.get(n - 1).multiply(Z.valueOf(n).pow(mPower).add(1));
    mF.add(t);
    // F' = F (log F)' in the exponential basis.
    for (int j = 0; j < n - 1; ++j) {
      t = t.subtract(Binomial.binomial(n - 1, j).multiply(mDerivative.get(j)).multiply(mF.get(n - 1 - j)));
    }
    mDerivative.add(t);
    final Z[] qr = t.divideAndRemainder(Functions.FACTORIAL.z(n - 1));
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral logarithmic coefficient");
    }
    return qr[0];
  }
}
