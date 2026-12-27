package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A325061 E.g.f. A(x) satisfies: x = Sum_{n&gt;=1} x^n * exp(n^2*x) / A(x)^n.
 * @author Gregory Morse
 */
public class A325061 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A325061() {
    super(1, true, Q::new, (k, s) -> {
      final Series<Q> t = SQ.multiply(RationalSeriesEnum.EXP.s(SQ.multiply(SQ.x(), new Q((k + 1) * (k + 1)))), SQ.pow(s, -k));
      return k == 1 ? SQ.add(t, SQ.shift(SQ.subtract(RationalSeriesEnum.EXP.s(), SQ.one()), -1)) : t;
    });
  }
}
