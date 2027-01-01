package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A214930 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} 1/n! * Product_{k=1..n} log(1 + x*A(x)^k).
 * @author Gregory Morse
 */
public class A214930 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A214930() {
    super(1, true, Q::new, (k, a) -> {
      Series<Q> g = SQ.one();
      for (int j = 1; j <= k; ++j) {
        final Series<Q> h = RationalSeriesEnum.LOG1P.s(SQ.shift(SQ.pow(a, j), 1));
        g = SQ.multiply(g, SQ.shift(h, -1));
      }
      return SQ.divide(g, new Q(Functions.FACTORIAL.z(k)));
    });
  }
}
