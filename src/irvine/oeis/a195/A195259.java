package irvine.oeis.a195;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A195259 G.f.: A(x) = 1 + Sum_{n&gt;=1} x^n*A(x)^(3^(n-1)).
 * @author Gregory Morse
 */
public class A195259 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A195259() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(3).pow(exact(new Q(k).subtract(new Q(1))).longValueExact())));
  }
}
