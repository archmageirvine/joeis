package irvine.oeis.a013;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.a001.A001187;
import irvine.oeis.gf.EgfSequence;

/**
 * A013922 Number of labeled connected graphs with n nodes and 0 cutpoints (blocks or nonseparable graphs).
 * @author Sean A. Irvine
 */
public class A013922 extends EgfSequence {

  /** Construct the sequence. */
  public A013922() {
    super(1, SQ.integrate(RationalSeriesEnum.LOG1P.s(SQ.subtract(SQ.divide(SQ.x(), SQ.reversion(SQ.shift(Series.createEgf(new A001187().skip()), 1))), SQ.one()))));
  }
}
