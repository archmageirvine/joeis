package irvine.oeis.a000;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a052.A052894;
import irvine.oeis.gf.EgfSequence;

/**
 * A000763 Number of interval orders constructed from n intervals of generic lengths.
 * @author Sean A. Irvine
 */
public class A000763 extends EgfSequence {

  /** Construct the sequence. */
  public A000763() {
    super(1, RationalSeriesEnum.EXP.s(SQ.integrate(SQ.pow(Series.createEgf((Sequence) new A052894()), 2))));
  }
}
