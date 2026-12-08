package irvine.oeis.a107;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A107594 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * A(x)^(n^2-n).
 * @author Gregory Morse
 */
public class A107594 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A107594() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(k).pow(exact(new Q(2)).longValueExact()).subtract(new Q(k))));
  }
}
