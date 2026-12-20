package irvine.oeis.a002;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a010.A010815;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A002284 q-expansion of modular form of weight 13/2: eta(8 tau)^12 * theta(tau).
 * @author Sean A. Irvine
 */
public class A002284 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> eta = Series.create(new A010815());
    final Series<Q> num = SQ.multiply(SQ.pow(SQ.substitute(eta, 2), 5), SQ.pow(SQ.substitute(eta, 8), 12));
    return SQ.shift(SQ.divide(num, SQ.square(SQ.multiply(eta, SQ.substitute(eta, 4)))), 4);
  }

  /** Construct the sequence. */
  public A002284() {
    super(0, gf());
  }
}
