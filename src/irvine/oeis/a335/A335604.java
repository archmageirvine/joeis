package irvine.oeis.a335;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A335604 Number of 9-regular cubic partitions of n.
 * @author Sean A. Irvine
 */
public class A335604 extends GfSequence {

  private static Series<Q> f(final long m) {
    return Series.createProduct("1 - x^(" + m + "*k)", 1, k -> k / m);
  }

  /** Construct the sequence. */
  public A335604() {
    super(0, SQ.divide(SQ.multiply(f(9), f(18)), SQ.multiply(f(1), f(2))));
  }
}
