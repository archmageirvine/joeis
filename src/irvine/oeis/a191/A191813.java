package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191813 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^(n^2)*A(x)^(n^3).
 * @author Gregory Morse
 */
public class A191813 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191813() {
    super(1, false, k -> new Q(k).pow(exact(new Q(2)).longValueExact()), (k, a) -> SQ.powE(a, new Q(k).pow(exact(new
      Q(3)).longValueExact())));
  }
}
