package irvine.oeis.cons;

import java.util.function.IntFunction;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * Decimal expansion of a series whose terms are bounded in magnitude by 2^(-k) for k &gt;= 16.
 * @author Gregory Morse
 */
public class RapidRealSum extends DecimalExpansionSequence {

  /**
   * Sum the series with an absolute tail bound, allowing for zero terms.
   * @param start starting index
   * @param geometric true if the absolute ratio is at most 1/2 from k = 16 onward
   * @param term summand at k, with absolute value at most 2^(-k) for k &gt;= 16
   * @return the sum
   */
  public static CR sum(final int start, final boolean geometric, final IntFunction<CR> term) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int bits = Math.max(16, 4 - precision);
        // A guard word covers the rounding of all individual summands.
        final int guard = bits + Integer.SIZE;
        Z sum = Z.ZERO;
        for (int k = start; k < bits; ++k) {
          final Z t = term.apply(k).getApprox(-guard);
          if (geometric && k >= 16 && t.isZero()) {
            break;
          }
          sum = sum.add(t);
        }
        return scale(sum, -guard - precision);
      }
    };
  }

  protected RapidRealSum(final int offset, final int start, final boolean geometric, final IntFunction<CR> term) {
    super(offset, sum(start, geometric, term));
  }
}
