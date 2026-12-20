package irvine.oeis.a006;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000055;
import irvine.oeis.gf.EgfSequence;

/**
 * A006802 Log of e.g.f. for trees A000055(n-1).
 * @author Sean A. Irvine
 */
public class A006802 extends EgfSequence {

  /** Construct the sequence. */
  public A006802() {
    super(1, RationalSeriesEnum.LOG1P.s(SQ.integrate(Series.createEgf((Sequence) new A000055()))));
  }
}
