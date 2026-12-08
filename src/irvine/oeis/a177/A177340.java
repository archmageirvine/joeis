package irvine.oeis.a177;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A177340 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^(n(3n-1)/2).
 * @author Gregory Morse
 */
public class A177340 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A177340() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(k).multiply(new Q(3).multiply(new Q(k)).subtract(new
      Q(1))).divide(new Q(2))));
  }
}
