package irvine.oeis.a023;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a007.A007360;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A023892 Derivative of log of A007360.
 * @author Sean A. Irvine
 */
public class A023892 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> s = Series.create(new A007360());
    return SQ.shift(SQ.divide(SQ.diff(s), s), 1);
  }

  /** Construct the sequence. */
  public A023892() {
    super(1, gf());
  }
}
