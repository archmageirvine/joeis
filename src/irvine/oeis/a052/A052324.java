package irvine.oeis.a052;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A052324 Number of increasing rooted trees with a forbidden limb of length 3.
 * @author Sean A. Irvine
 */
public class A052324 extends EgfSequence {

  /** Construct the sequence. */
  public A052324() {
    super(0, SQ.negate(RationalSeriesEnum.LOG1P.s(SQ.negate(SQ.integrate(SeriesParser.parse("exp(-x^3/6)"))))));
  }
}
