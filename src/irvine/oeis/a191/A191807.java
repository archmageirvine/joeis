package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191807 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^(n^5).
 * @author Gregory Morse
 */
public class A191807 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191807() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(k).pow(exact(new Q(5)).longValueExact())));
  }
}
