package irvine.oeis.a013;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A013923 Number of labeled connected graphs with n vertices and 1 cutpoint.
 * @author Sean A. Irvine
 */
public class A013923 extends EgfSequence {

  private static Series<Q> egf() {
    final Series<Q> d = SQ.diff(new A013922().s());
    return SQ.shift(SQ.subtract(RationalSeriesEnum.EXP.s(d), d), 1);
  }

  /** Construct the sequence. */
  public A013923() {
    super(3, egf());
  }
}
