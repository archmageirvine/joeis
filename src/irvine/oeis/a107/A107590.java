package irvine.oeis.a107;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A107590 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * A(x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A107590 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A107590() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(k).multiply(new Q(k).subtract(new Q(1))).divide(new Q(2))));
  }
}
