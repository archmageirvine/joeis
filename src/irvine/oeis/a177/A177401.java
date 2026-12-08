package irvine.oeis.a177;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A177401 G.f.: A(x) = Sum_{n&gt;=0} x^n*A(x)^(n*2^n/2).
 * @author Gregory Morse
 */
public class A177401 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A177401() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(k).multiply(new Q(2).pow(exact(new
      Q(k)).longValueExact())).divide(new Q(2))));
  }
}
