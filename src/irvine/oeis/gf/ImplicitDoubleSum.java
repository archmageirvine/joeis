package irvine.oeis.gf;

import irvine.math.q.Q;
import irvine.math.series.Series;

/**
 * Implicit series with the nonconstant part summed over two nonnegative indices.
 * @author Gregory Morse
 */
public class ImplicitDoubleSum extends ImplicitSeriesSum {

  /** A summand after removing the factor <code>x^(n+j)</code>. */
  @FunctionalInterface
  protected interface Term {
    /**
     * Compute a summand.
     * @param n first index
     * @param j second index
     * @param a unknown series
     * @return remaining factor
     */
    Series<Q> term(long n, long j, Series<Q> a);
  }

  /**
   * Solve <code>A = 1 + sum x^(n+j) term(n,j,A)</code>, omitting (0,0).
   * @param exponential whether to scale by the factorial
   * @param term summand
   */
  protected ImplicitDoubleSum(final boolean exponential, final Term term) {
    super(1, exponential, Q::new, (k, a) -> {
      Series<Q> sum = SQ.zero();
      for (long j = 0; j <= k; ++j) {
        sum = SQ.add(sum, term.term(k - j, j, a));
      }
      return sum;
    });
  }
}
