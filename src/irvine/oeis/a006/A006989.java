package irvine.oeis.a006;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000670;
import irvine.oeis.gf.EgfSequence;

/**
 * A006989 Log of g.f. of numbers of preferential arrangements.
 * @author Sean A. Irvine
 */
public class A006989 extends EgfSequence {

  /** Construct the sequence. */
  public A006989() {
    super(0, SQ.diff(RationalSeriesEnum.LOG1P.s(SQ.integrate(Series.createEgf((Sequence) new A000670())))));
  }
}
