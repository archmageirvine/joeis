package irvine.oeis.a071;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A071075 Number of permutations that avoid the generalized pattern 132-4.
 * @author Sean A. Irvine
 */
public class A071075 extends EgfSequence {

  private static Series<Q> egf() {
    final Series<Q> integral = SQ.integrate(SeriesParser.parse("exp(-x^2/2)"));
    return RationalSeriesEnum.EXP.s(SQ.integrate(SQ.divide(SQ.one(), SQ.subtract(SQ.one(), integral))));
  }

  /** Construct the sequence. */
  public A071075() {
    super(0, egf());
  }
}
