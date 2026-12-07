package irvine.oeis.a195;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A195260 G.f.: A(x) = 1 + Sum_{n&gt;=1} x^n*A(x)^(3^n).
 * @author Gregory Morse
 */
public class A195260 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A195260() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(3).pow(exact(new Q(k)).longValueExact())));
  }
}
