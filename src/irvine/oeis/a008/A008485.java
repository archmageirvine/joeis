package irvine.oeis.a008;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a010.A010815;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A008485 Coefficient of x^n in Product_{k&gt;=1} 1/(1-x^k)^n.
 * @author Sean A. Irvine
 */
public class A008485 extends IntegerGfSequence {

  // By Lagrange inversion, [t^n] P(t)^(n) = [x^n] x*y'(x)/y(x),
  // where P is the partition series and y = x*P(y).
  private static Series<Q> gf() {
    final Series<Q> y = SQ.reversion(SQ.shift(Series.create(new A010815()), 1));
    return SQ.divide(SQ.diff(y), SQ.shift(y, -1));
  }

  /** Construct the sequence. */
  public A008485() {
    super(0, gf());
  }
}
