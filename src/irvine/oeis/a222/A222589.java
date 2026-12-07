package irvine.oeis.a222;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A222589 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*(1 + n*x)^n * A(x)^n / (1 + x*A(x) + n*x^2*A(x))^n.
 * @author Gregory Morse
 */
public class A222589 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A222589() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.multiply(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.monomial(new Q(k), 0), SQ.x())), exact(new Q(k)).longValueExact()), SQ.powE(a, new Q(k))),
      SQ.pow(SQ.add(SQ.add(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.x(), a)),
      SQ.multiply(SQ.multiply(SQ.monomial(new Q(k), 0), SQ.pow(SQ.x(), exact(new Q(2)).longValueExact())), a)),
      exact(new Q(k)).longValueExact())));
  }
}
