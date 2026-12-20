package irvine.oeis.a003;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a000.A000088;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A003083 Sum a(n) x^n / n = log (1 + Sum g(n) x^n ), where g(n) is # graphs on n nodes (A000088).
 * @author Sean A. Irvine
 */
public class A003083 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> s = Series.create(new A000088());
    return SQ.shift(SQ.divide(SQ.diff(s), s), 1);
  }

  /** Construct the sequence. */
  public A003083() {
    super(1, gf());
  }
}
