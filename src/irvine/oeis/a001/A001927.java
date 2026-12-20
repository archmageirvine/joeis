package irvine.oeis.a001;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A001927 Number of connected partially ordered sets with n labeled points.
 * @author Sean A. Irvine
 */
public class A001927 extends EgfSequence {

  /** Construct the sequence. */
  public A001927() {
    super(0, SQ.add(SQ.one(), RationalSeriesEnum.LOG1P.s(SQ.integrate(Series.createEgf(new A001035().skip())))));
  }
}
