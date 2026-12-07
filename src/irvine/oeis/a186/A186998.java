package irvine.oeis.a186;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A186998 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*(1 + x*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A186998 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A186998() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.x(), SQ.powE(a, new
      Q(k)))), exact(new Q(k)).longValueExact()));
  }
}
