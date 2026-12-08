package irvine.oeis.a157;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A157134 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^(n^2) * A(x)^n.
 * @author Gregory Morse
 */
public class A157134 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A157134() {
    super(1, false, k -> new Q(k).pow(exact(new Q(2)).longValueExact()), (k, a) -> SQ.powE(a, new Q(k)));
  }
}
