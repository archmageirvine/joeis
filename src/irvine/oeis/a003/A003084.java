package irvine.oeis.a003;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a000.A000273;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A003084 Related to number of digraphs.
 * @author Sean A. Irvine
 */
public class A003084 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> s = Series.create(new A000273());
    return SQ.shift(SQ.divide(SQ.diff(s), s), 1);
  }

  /** Construct the sequence. */
  public A003084() {
    super(1, gf());
  }
}
