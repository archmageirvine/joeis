package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191805 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^(n^3).
 * @author Gregory Morse
 */
public class A191805 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191805() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(k).pow(exact(new Q(3)).longValueExact())));
  }
}
