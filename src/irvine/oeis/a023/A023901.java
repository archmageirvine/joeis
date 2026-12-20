package irvine.oeis.a023;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.a002.A002126;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A023901 Derivative of log of A002126.
 * @author Sean A. Irvine
 */
public class A023901 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A023901() {
    super(1, SQ.multiply(SQ.x(), SQ.diff(RationalSeriesEnum.LOG1P.s(SQ.subtract(Series.create(new A002126()), SQ.one())))));
  }
}
