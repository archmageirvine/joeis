package irvine.oeis.a234;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A234303 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} Product_{k=1..n} Integral A(x)^(2*k-1) dx.
 * @author Gregory Morse
 */
public class A234303 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A234303() {
    super(1, true, Q::new, (k, a) -> {
      Series<Q> g = SQ.one();
      for (int j = 1; j <= k; ++j) {
        g = SQ.multiply(g, SQ.shift(SQ.integrate(SQ.pow(a, 2L * j - 1)), -1));
      }
      return g;
    });
  }
}
