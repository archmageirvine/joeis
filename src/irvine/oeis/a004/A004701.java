package irvine.oeis.a004;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A004701 Expansion of e.g.f. 1/(4 - exp(x) - exp(2*x) - exp(3*x)).
 * @author Sean A. Irvine
 */
public class A004701 extends EgfSequence {

  private static Series<Q> egf(final int terms) {
    Series<Q> den = SQ.coerce(terms);
    for (int k = 1; k < terms; ++k) {
      den = SQ.subtract(den, RationalSeriesEnum.EXP.s(SQ.monomial(Q.valueOf(k), 1)));
    }
    return SQ.inverse(den);
  }

  /**
   * Construct the sequence for a given denominator.
   * @param terms number of terms in the denominator
   */
  protected A004701(final int terms) {
    super(0, egf(terms));
  }

  /** Construct the sequence. */
  public A004701() {
    this(4);
  }
}
