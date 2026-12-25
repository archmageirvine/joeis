package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.math.cr.Zeta;
import irvine.math.z.Z;

/**
 * Abscissas from the real digamma function near its negative-axis zeros.
 * @author Gregory Morse
 */
public class GammaStationaryPoint extends DecimalExpansionSequence {
  private static final CR LOW = CR.ONE.shiftRight(2);
  private static final CR HIGH = CR.ONE.shiftRight(1);

  private static CR nearOne(final CR t) {
    final CR tail = new CR() {
      @Override
      protected Z approximate(final int precision) {
        if (precision >= 0) {
          return Z.ZERO;
        }
        final int work = precision - 12;
        final Z unit = Z.ONE.shiftLeft(-work);
        final Z x = t.getApprox(work);
        Z sum = Z.ZERO;
        // The shifted zeta coefficients are O(2^-k) and t <= 1/2.
        // This leaves a geometrically bounded tail with ratio at most 1/4.
        for (int k = (-work + 8) / 2; k >= 1; --k) {
          sum = sum.multiply(x).shiftRight(-work).add(Zeta.zeta(k + 1L).getApprox(work).subtract(unit));
        }
        return scale(sum.multiply(x).shiftRight(-work), -12);
      }
    };
    return CR.GAMMA.negate().subtract(t.divide(CR.ONE.subtract(t))).subtract(tail);
  }

  private static CR positive(final int n, final CR t) {
    CR psi = nearOne(t);
    for (int j = 1; j < n; ++j) {
      psi = psi.add(CR.valueOf(j).subtract(t).inverse());
    }
    return psi;
  }

  private static CR negativeZero(final int interval) {
    final CR root = new UnaryCrFunction() {
      @Override
      public CR execute(final CR t) {
        final CR angle = CR.PI.multiply(t);
        return positive(interval + 1, t).subtract(CR.PI.multiply(angle.cos()).divide(angle.sin()));
      }
    }.inverseMonotone(LOW, HIGH).execute(CR.ZERO);
    return CR.valueOf(interval).subtract(root);
  }

  /**
   * Invert the digamma function on the part of (3,4) needed here.
   * @param level function value
   * @return positive argument
   */
  public static CR positiveLevel(final CR level) {
    return CR.FOUR.subtract(new UnaryCrFunction() {
      @Override
      public CR execute(final CR t) {
        return positive(4, t);
      }
    }.inverseMonotone(LOW, HIGH).execute(level));
  }

  /**
   * Construct the magnitude of the stationary point in (-n,-n+1).
   * @param offset sequence offset
   * @param n number of the interval
   */
  protected GammaStationaryPoint(final int offset, final int n) {
    super(offset, negativeZero(n));
  }
}
