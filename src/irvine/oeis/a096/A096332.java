package irvine.oeis.a096;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A096332 Number of connected planar graphs on n labeled nodes.
 * @author Sean A. Irvine
 */
public class A096332 extends EgfSequence {

  private static Series<Q> egf() {
    final Series<Q> blocks = SQ.shift(Series.create(new A096331()), 3);
    final Series<Q> b = SQ.add(SQ.monomial(Q.HALF, 2), SQ.hadamardMultiply(blocks, RationalSeriesEnum.EXP.s()));
    return SQ.integrate(SQ.shift(SQ.reversion(SQ.divide(SQ.x(), RationalSeriesEnum.EXP.s(SQ.diff(b)))), -1));
  }

  /** Construct the sequence. */
  public A096332() {
    super(1, egf());
  }
}
