package irvine.oeis.a223;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A223895 E.g.f.: A(x) = Sum_{n&gt;=0} 1/n! * Product_{k=1..n} -log(1 - sinh(k*x)).
 * @author Gregory Morse
 */
public class A223895 extends ImplicitSeriesSum {

  protected A223895(final RationalSeriesEnum function, final boolean power) {
    super(1, true, Q::new, (k, a) -> {
      Series<Q> g = SQ.one();
      for (long j = power ? k : 1; j <= k; ++j) {
        final Series<Q> t = function.s(SQ.monomial(new Q(j), 1));
        final Series<Q> h = SQ.negate(SQ.shift(RationalSeriesEnum.LOG1P.s(SQ.negate(t)), -1));
        g = power ? SQ.pow(h, k) : SQ.multiply(g, h);
      }
      return SQ.divide(g, new Q(Functions.FACTORIAL.z(k)));
    });
  }

  /** Construct the sequence. */
  public A223895() {
    this(RationalSeriesEnum.SINH, false);
  }
}
