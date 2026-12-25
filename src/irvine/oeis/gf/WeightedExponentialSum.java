package irvine.oeis.gf;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of Sum_{m &gt;= 0} (m^p*x*H_m(x))^m exp(-m^p*x*H_m(x))/m!,
 * where H_m(x) = (1 + sign(s)*m^r*x)^s.
 * @author Gregory Morse
 */
public class WeightedExponentialSum extends Sequence0 {
  private final int mP;
  private final int mR;
  private final int mS;
  private int mN = -1;

  /**
   * Construct the series.
   * @param p exponent of the outer weight
   * @param r exponent of the inner weight
   * @param s positive for a polynomial factor, negative for a reciprocal factor
   */
  protected WeightedExponentialSum(final int p, final int r, final int s) {
    mP = p;
    mR = r;
    mS = s;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Group by the total exponent of x*H_m(x). The alternating sum over m
    // of binomial(k,m)*m^(p*k+r*j), divided by k!, is a Stirling number.
    Z total = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      final int j = mN - k;
      final long e = (long) mP * k + (long) mR * j;
      final long upper = mS > 0 ? (long) mS * k : -(long) mS * k + j - 1;
      if (e >= k && j <= upper) {
        total = total.add(Binomial.binomial(upper, j).multiply(Functions.STIRLING2.z(e, k)));
      }
    }
    return total;
  }
}
