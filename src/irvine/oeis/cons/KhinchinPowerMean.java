package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Decimal expansion of a negative-order Khinchin mean.
 * @author Gregory Morse
 */
public class KhinchinPowerMean extends DecimalExpansionSequence {

  private static final int CUTOFF = 8;

  private static final CR GEOMETRIC_MEAN = new CR() {
    @Override
    protected Z approximate(final int precision) {
      if (precision >= 0) {
        return Z.ZERO;
      }
      final int bits = -precision + 49 - Integer.numberOfLeadingZeros(-precision);
      final Z unit = Z.ONE.shiftLeft(bits);
      Z total = Z.ZERO;
      Q alternating = Q.ONE;
      // Same series as A002210. For larger orders, sum powers directly.
      // If s > bits/5 + 2, the integral after 32 is below 2^-bits.
      for (int k = 1; k <= bits / 2 + 2; ++k) {
        final int s = 2 * k;
        final Z powers;
        if (s > bits / 5 + 2) {
          Z sum = Z.ZERO;
          for (int j = 2; j <= 32; ++j) {
            sum = sum.add(unit.divide(Z.valueOf(j).pow(s)));
          }
          powers = sum;
        } else {
          powers = Zeta.zeta(s).subtract(CR.ONE).getApprox(-bits);
        }
        total = total.add(powers.multiply(alternating.num()).divide(alternating.den().multiply(k)));
        alternating = alternating.subtract(new Q(1, s * (s + 1L)));
      }
      return scale(total, -bits - precision);
    }
  }.divide(CR.LOG2).exp();

  /**
   * Return the order-zero (geometric) mean.
   * @return the geometric mean
   */
  public static CR geometricMean() {
    return GEOMETRIC_MEAN;
  }

  private static CR mean(final int exponent) {
    CR head = CR.ZERO;
    for (long n = 1; n < CUTOFF; ++n) {
      head = head.add(CR.valueOf(new Q((n + 1) * (n + 1), n * (n + 2))).log().divide(Z.valueOf(n).pow(exponent)));
    }
    final CR tail = new CR() {
      @Override
      protected Z approximate(final int precision) {
        if (precision >= 0) {
          return Z.ZERO;
        }
        final int guard = 40 - Integer.numberOfLeadingZeros(-precision);
        final int work = precision - guard;
        final int limit = -work / 2 + 3;
        Z sum = Z.ZERO;
        // Expand 2*log(1+1/n) - log(1+2/n) for n >= 8. The omitted
        // tail is bounded by 12 * 4^(-limit), using sum_{n>=8}(8/n)^2 <= 9.
        for (int k = 2; k <= limit; ++k) {
          final int s = exponent + k;
          CR powerSum = Zeta.zeta(s).subtract(CR.ONE);
          for (int n = 2; n < CUTOFF; ++n) {
            powerSum = powerSum.subtract(CR.valueOf(new Q(Z.ONE, Z.valueOf(n).pow(s))));
          }
          final Q coefficient = new Q(Z.ONE.shiftLeft(k).subtract(2), Z.valueOf(k));
          sum = sum.signedAdd((k & 1) == 0, powerSum.multiply(coefficient).getApprox(work));
        }
        return scale(sum, -guard);
      }
    };
    return CR.LOG2.divide(head.add(tail)).log().divide(exponent).exp();
  }

  /**
   * Construct the mean of order -exponent.
   * @param offset sequence offset
   * @param exponent positive magnitude of the order
   */
  protected KhinchinPowerMean(final int offset, final int exponent) {
    super(offset, mean(exponent));
  }
}
