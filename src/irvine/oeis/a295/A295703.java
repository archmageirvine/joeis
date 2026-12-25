package irvine.oeis.a295;

import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A295703 Expansion of R(x*R(x)), where R(x) = 1/(1 + x/(1 + x^2/(1 + x^3/(1 + x^4/(1 + ...))))), a continued fraction (g.f. for A007325).
 * @author Gregory Morse
 */
public class A295703 extends GfSequence {

  /** Construct the sequence. */
  public A295703() {
    super(0, series());
  }

  private static Series<Q> series() {
    final Series<Q> r = Series.toQ(new ContinuedFractionSeries(k -> k, k -> Polynomial.create(-1), k -> 0));
    return SQ.substitute(r, SQ.shift(r, 1));
  }
}
