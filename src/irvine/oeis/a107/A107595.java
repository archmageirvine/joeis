package irvine.oeis.a107;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A107595 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * A(x)^(n^2).
 * @author Gregory Morse
 */
public class A107595 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A107595() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(k).pow(exact(new Q(2)).longValueExact())));
  }
}
