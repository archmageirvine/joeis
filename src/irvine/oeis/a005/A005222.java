package irvine.oeis.a005;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A005222 Number of Dyck paths of knight moves.
 * @author Sean A. Irvine
 */
public class A005222 extends IntegerGfSequence {

  static Series<Q> paths() {
    final Series<Q> s = SeriesParser.parse("sqrt(1-4*x+4*x^2-4*x^4)");
    final Series<Q> m = SQ.create(Q.ONE, Q.TWO);
    final Series<Q> t = SeriesParser.parse("1-4*x^2-2*x^4");
    final Series<Q> u = SQ.sqrt(SQ.divide(SQ.add(t, SQ.multiply(m, s)), Q.TWO));
    return SQ.divide(SQ.shift(SQ.subtract(SQ.add(m, s), SQ.multiply(u, Q.TWO)), -2), Q.FOUR);
  }

  private static Series<Q> gf() {
    final Series<Q> a = paths();
    return SQ.add(a, SQ.divide(SQ.shift(SQ.pow(a, 3), 4), SQ.square(SQ.subtract(SQ.one(), SQ.shift(a, 1)))));
  }

  /** Construct the sequence. */
  public A005222() {
    super(0, gf());
  }
}
