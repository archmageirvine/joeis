package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192315 G.f. A(x) satisfies: A(x)^2 = Sum_{n&gt;=0} x^n*A(x)^(2^n).
 * @author Gregory Morse
 */
public class A192315 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192315() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(2).pow(exact(new Q(k)).longValueExact()).subtract(new Q(1))));
  }
}
