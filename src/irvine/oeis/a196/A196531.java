package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A196531 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} exp(A(x)^n - 1)*A(x)^n*x^n/n!.
 * @author Gregory Morse
 */
public class A196531 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A196531() {
    super(1, true, Q::new, (k, a) -> {
      final Series<Q> g = SQ.pow(a, k);
      final Series<Q> h = RationalSeriesEnum.EXP.s(SQ.subtract(g, SQ.one()));
      return SQ.divide(SQ.multiply(g, h), new Q(Functions.FACTORIAL.z(k)));
    });
  }
}
