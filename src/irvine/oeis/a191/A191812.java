package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191812 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^binomial(n+5,6).
 * @author Gregory Morse
 */
public class A191812 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191812() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(Binomial.binomial(exact(new Q(k).add(new
      Q(5))).longValueExact(), exact(new Q(6)).longValueExact()))));
  }
}
