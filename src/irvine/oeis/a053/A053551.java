package irvine.oeis.a053;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A053551 REVEGF transform of [1,2,12,152,3640,...] (A053549).
 * @author Sean A. Irvine
 */
public class A053551 extends EgfSequence {

  private static Series<Q> egf() {
    final Series<Q> s = SQ.shift(SQ.diff(Series.createEgf(new A053549())), 1);
    return SQ.negate(SQ.substitute(SQ.reversion(s), SQ.negate(SQ.x())));
  }

  /** Construct the sequence. */
  public A053551() {
    super(1, egf());
  }
}
