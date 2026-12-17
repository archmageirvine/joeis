package irvine.oeis.gf;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Positive and negative odd powers in the bilateral sum of (x - x^m)^m/m.
 * @author Gregory Morse
 */
public class OddPowerLogarithm extends Sequence1 {

  private final boolean mPositive;
  private final boolean mNegative;
  private long mN = -1;

  /**
   * Construct the series.
   * @param positive include positive exponents
   * @param negative include negative exponents
   */
  protected OddPowerLogarithm(final boolean positive, final boolean negative) {
    mPositive = positive;
    mNegative = negative;
  }

  /**
   * Return the coefficient of x^n/n for odd n.
   * @param n degree
   * @return scaled coefficient
   */
  protected Z coefficient(final Z n) {
    if (Z.ONE.equals(n)) {
      return mNegative ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    // At degree n, m - 1 divides n - 1 for positive m, and
    // |m| + 1 divides n - 1 for negative m.
    for (final Z d : Jaguar.factor(n.subtract(1)).divisors()) {
      if (d.isEven()) {
        final Z q = n.subtract(1).divide(d);
        if (mPositive) {
          final Z m = d.add(1);
          final Z j = q.subtract(1);
          if (j.compareTo(m) <= 0) {
            final Z term = Binomial.binomial(m, j).multiply(n).divide(m);
            sum = j.isEven() ? sum.add(term) : sum.subtract(term);
          }
        }
        if (mNegative) {
          final Z m = d.subtract(1);
          final Z j = q.subtract(d).add(2);
          if (j.signum() >= 0) {
            sum = sum.add(Binomial.binomial(m.add(j).subtract(1), j).multiply(n).divide(m));
          }
        }
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    mN += 2;
    return coefficient(Z.valueOf(mN));
  }
}
