package irvine.oeis.a001;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.a047.A047863;
import irvine.oeis.gf.EgfSequence;

/**
 * A001832 Number of labeled connected bipartite graphs on n nodes.
 * @author Sean A. Irvine
 */
public class A001832 extends EgfSequence {

  /** Construct the sequence. */
  public A001832() {
    super(1, SQ.divide(RationalSeriesEnum.LOG1P.s(SQ.subtract(Series.createEgf(new A047863()), SQ.one())), Q.TWO));
  }
}
