package irvine.oeis.a301;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A301433 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n * (1 + (1+x)^n * A(x))^n.
 * @author Gregory Morse
 */
public class A301433 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A301433() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.x()), exact(new Q(k)).longValueExact()), a)),
      exact(new Q(k)).longValueExact()));
  }
}
