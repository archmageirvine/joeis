package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192209 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^(n^2)/(1 - x*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A192209 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192209() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.powE(a, new Q(k).pow(exact(new Q(2)).longValueExact())),
      SQ.pow(SQ.subtract(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.x(), SQ.powE(a, new Q(k)))), exact(new
      Q(k)).longValueExact())));
  }
}
