package irvine.oeis.a058;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a000.A000084;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A058756 G.f. is (1-S)/(1+S), where S = g.f. for A000084.
 * @author Sean A. Irvine
 */
public class A058756 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> s = SQ.shift(Series.create(new A000084()), 1);
    return SQ.divide(SQ.subtract(SQ.one(), s), SQ.add(SQ.one(), s));
  }

  /** Construct the sequence. */
  public A058756() {
    super(0, gf());
  }
}
