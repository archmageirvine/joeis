package irvine.oeis.a195;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A195067 G.f. A(x) satisfies A(x) = Sum{n&gt;=0} x^n * A(2*n*x).
 * @author Gregory Morse
 */
public class A195067 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A195067() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(2).multiply(new Q(k)), 0),
      SQ.x())));
  }
}
