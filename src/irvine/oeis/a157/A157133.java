package irvine.oeis.a157;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A157133 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^(n(n+1)/2) * A(x)^n.
 * @author Gregory Morse
 */
public class A157133 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A157133() {
    super(1, false, k -> new Q(k).multiply(new Q(k).add(new Q(1))).divide(new Q(2)), (k, a) -> SQ.powE(a, new Q(k)));
  }
}
