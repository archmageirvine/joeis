package irvine.oeis.a121;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A121355 Number of transitive PSL_2(ZZ) actions on a finite labeled set of size n.
 * @author Sean A. Irvine
 */
public class A121355 extends EgfSequence {

  /** Construct the sequence. */
  public A121355() {
    super(1, RationalSeriesEnum.LOG1P.s(SQ.subtract(Series.createEgf(new A121357()), SQ.one())));
  }
}
