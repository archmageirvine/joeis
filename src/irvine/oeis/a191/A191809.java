package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191809 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^binomial(n+2,3).
 * @author Gregory Morse
 */
public class A191809 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191809() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(Binomial.binomial(exact(new Q(k).add(new
      Q(2))).longValueExact(), exact(new Q(3)).longValueExact()))));
  }
}
