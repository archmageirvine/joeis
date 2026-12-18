package irvine.oeis.a335;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A335602 Number of 3-regular cubic partitions of n.
 * @author Sean A. Irvine
 */
public class A335602 extends GfSequence {

  private static Series<Q> f(final long m) {
    return Series.createProduct("1 - x^(" + m + "*k)", 1, k -> k / m);
  }

  /** Construct the sequence. */
  public A335602() {
    super(0, SQ.divide(SQ.multiply(f(3), f(6)), SQ.multiply(f(1), f(2))));
  }
}
