package irvine.oeis.a004;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A004114 Number of trees with n nodes and 2-colored internal (non-leaf) nodes.
 * @author Sean A. Irvine
 */
public class A004114 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> b = SQ.shift(Series.create(new A004113()), 1);
    final Series<Q> pairs = SQ.divide(SQ.subtract(SQ.square(b), SQ.substitute(b, 2)), Q.TWO);
    return SQ.subtract(SQ.add(SQ.one(), SQ.subtract(b, SQ.shift(b, 1))), pairs);
  }

  /** Construct the sequence. */
  public A004114() {
    super(0, gf());
  }
}
