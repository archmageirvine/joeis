package irvine.oeis.a107;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A107592 G.f. satisfies: A(x)^2 = Sum_{n&gt;=0} x^n * A(x)^((n+1)*(n+2)/2).
 * @author Gregory Morse
 */
public class A107592 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A107592() {
    super(2, 1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(k).add(new Q(1)).multiply(new Q(k).add(new
      Q(2))).divide(new Q(2))));
  }
}
