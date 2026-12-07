package irvine.oeis.a177;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A177402 G.f.: A(x) = Sum_{n&gt;=0} x^n*A(x)^(n*2^n).
 * @author Gregory Morse
 */
public class A177402 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A177402() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(k).multiply(new Q(2).pow(exact(new Q(k)).longValueExact()))));
  }
}
