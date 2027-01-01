package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A196125 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} exp(x*A(x)^(2*n) - 1)/n!.
 * @author Gregory Morse
 */
public class A196125 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A196125() {
    super(1, true, Q::new, (k, a) -> {
      final Series<Q> g = SQ.pow(a, 2 * k);
      final Series<Q> h = RationalSeriesEnum.EXP.s(SQ.subtract(g, SQ.one()));
      return SQ.divide(h, new Q(Functions.FACTORIAL.z(k)));
    });
  }
}
