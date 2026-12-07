package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191810 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^binomial(n+3,4).
 * @author Gregory Morse
 */
public class A191810 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191810() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(Binomial.binomial(exact(new Q(k).add(new
      Q(3))).longValueExact(), exact(new Q(4)).longValueExact()))));
  }
}
