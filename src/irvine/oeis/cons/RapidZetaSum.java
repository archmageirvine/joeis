package irvine.oeis.cons;

import java.util.function.IntFunction;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.z.Z;

/**
 * Decimal expansion of a rapidly convergent series of zeta values.
 * @author Gregory Morse
 */
public class RapidZetaSum extends DecimalExpansionSequence {

  /**
   * Zeta at an integer greater than one.
   * @param s argument
   * @return zeta(s)
   */
  protected static CR zeta(final int s) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        // For large arguments only a handful of terms are needed.
        if (s < 16 || -precision > 6L * s) {
          return Zeta.zeta(s).getApprox(precision);
        }
        if (precision > 0) {
          return Z.ZERO;
        }
        if (s > 2L - precision) {
          return Z.ONE.shiftLeft(-precision);
        }
        final Z unit = Z.ONE.shiftLeft(10 - precision);
        Z sum = unit;
        // Beyond 128 the tail is <= 128^(1-s)/(s-1), below one
        // working unit. Allow one further unit per division.
        for (int j = 2; j <= 128; ++j) {
          final Z t = unit.divide(Z.valueOf(j).pow(s));
          if (t.isZero()) {
            break;
          }
          sum = sum.add(t);
        }
        return scale(sum, -10);
      }
    };
  }

  /**
   * Construct the series. The absolute tail starting at n must be
   * bounded by 64 (n+1) / 2^n for n at least 16.
   * @param offset decimal offset
   * @param initial constant part
   * @param start first summation index
   * @param term summand
   */
  protected RapidZetaSum(final int offset, final CR initial, final int start, final IntFunction<CR> term) {
    super(offset, initial.add(new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int guard = 44 - Integer.numberOfLeadingZeros(Math.max(1, -precision));
        final int n = Math.max(32, guard - precision);
        Z sum = Z.ZERO;
        for (int k = start; k < n; ++k) {
          sum = sum.add(term.apply(k).getApprox(-n));
        }
        return scale(sum, -n - precision);
      }
    }));
  }
}
