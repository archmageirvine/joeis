package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191808 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^(n^6).
 * @author Gregory Morse
 */
public class A191808 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191808() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(k).pow(exact(new Q(6)).longValueExact())));
  }
}
