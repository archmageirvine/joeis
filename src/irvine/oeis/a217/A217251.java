package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A217251 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * exp(n*x*A(n*x)) / n!.
 * @author Gregory Morse
 */
public class A217251 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A217251() {
    super(1, true, Q::new, (k, a) -> {
      final Series<Q> t = SQ.monomial(new Q(k), 1);
      return SQ.divide(RationalSeriesEnum.EXP.s(SQ.multiply(t, SQ.substitute(a, t))), new Q(Functions.FACTORIAL.z(k)));
    });
  }
}
