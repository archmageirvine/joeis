package irvine.oeis.cons;

import java.util.function.IntFunction;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Decimal expansion of a rapidly convergent series of rationals.
 * @author Gregory Morse
 */
public class RapidRationalSum extends DecimalExpansionSequence {

  /**
   * Construct the series. Starting at the indicated cutoff the absolute
   * tail including term k must be at most eight times its magnitude.
   * For a negative cutoff use the bound 8 * 2^(-k/2) for k &gt;= 32 instead.
   * @param offset decimal offset
   * @param start initial summation index
   * @param cutoff first index with the relative bound, or -1 for the absolute bound
   * @param term summand
   */
  protected RapidRationalSum(final int offset, final int start, final int cutoff, final IntFunction<Q> term) {
    super(offset, new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int bits = Math.max(16, 6 - precision);
        // One guard word covers truncation of every summand for int indices.
        final int guard = Integer.SIZE;
        Z sum = Z.ZERO;
        for (int k = start; cutoff >= 0 || k < 2 * bits; ++k) {
          final Q q = term.apply(k);
          if (cutoff >= 0 && k >= cutoff && q.num().abs().shiftLeft(bits).compareTo(q.den()) <= 0) {
            break;
          }
          sum = sum.add(q.num().shiftLeft(bits + guard).divide(q.den()));
        }
        return scale(sum, -bits - guard - precision);
      }
    });
  }
}
