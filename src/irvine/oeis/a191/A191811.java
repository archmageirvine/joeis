package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191811 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^binomial(n+4,5).
 * @author Gregory Morse
 */
public class A191811 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191811() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(Binomial.binomial(exact(new Q(k).add(new
      Q(4))).longValueExact(), exact(new Q(5)).longValueExact()))));
  }
}
