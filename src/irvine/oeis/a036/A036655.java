package irvine.oeis.a036;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000084;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A036655 Numbers d_n used in recurrence for series-parallel numbers.
 * @author Sean A. Irvine
 */
public class A036655 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> s = SQ.shift(Series.create((Sequence) new A000084()), 1);
    return SQ.multiply(SQ.diff(s), SQ.divide(SQ.subtract(SQ.one(), s), SQ.add(SQ.one(), s)));
  }

  /** Construct the sequence. */
  public A036655() {
    super(0, gf());
  }
}
