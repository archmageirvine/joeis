package irvine.oeis.a301;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A301928 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * A(x)^(2*n^2) / (1 + x*A(x)^(2*n))^n.
 * @author Gregory Morse
 */
public class A301928 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A301928() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.powE(a, new Q(2).multiply(new Q(k).pow(exact(new
      Q(2)).longValueExact()))), SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.x(), SQ.powE(a, new
      Q(2).multiply(new Q(k))))), exact(new Q(k)).longValueExact())));
  }
}
