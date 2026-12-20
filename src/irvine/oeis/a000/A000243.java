package irvine.oeis.a000;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A000243 Number of trees with n nodes, 2 of which are labeled.
 * @author Sean A. Irvine
 */
public class A000243 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> trees = Series.create(new A000081());
    return SQ.divide(SQ.square(trees), SQ.subtract(SQ.one(), trees));
  }

  /** Construct the sequence. */
  public A000243() {
    super(2, gf());
  }
}
