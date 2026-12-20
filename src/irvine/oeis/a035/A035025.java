package irvine.oeis.a035;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a010.A010815;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A035025 Constant term of (normalized Delta)^(-n).
 * @author Sean A. Irvine
 */
public class A035025 extends IntegerGfSequence {

  // By Lagrange inversion, [t^n] P(t)^(24n) = [x^n] x*y'(x)/y(x),
  // where P is the partition series and y = x*P(y)^24.
  private static Series<Q> gf() {
    final Series<Q> y = SQ.reversion(SQ.shift(SQ.pow(Series.create(new A010815()), 24), 1));
    return SQ.divide(SQ.diff(y), SQ.shift(y, -1));
  }

  /** Construct the sequence. */
  public A035025() {
    super(1, gf());
  }
}
