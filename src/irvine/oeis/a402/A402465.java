package irvine.oeis.a402;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.a397.A397712;
import irvine.oeis.gf.EgfSequence;

/**
 * A402465 Number of weakly connected acyclic digraphs (or DAGs) on n labeled nodes in which every node has in-degree at most 3.
 * @author Sean A. Irvine
 */
public class A402465 extends EgfSequence {

  /** Construct the sequence. */
  public A402465() {
    super(1, RationalSeriesEnum.LOG1P.s(SQ.subtract(Series.createEgf(new A397712()), SQ.one())));
  }
}
