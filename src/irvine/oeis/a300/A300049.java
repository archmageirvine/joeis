package irvine.oeis.a300;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A300049 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n * (2 + 3*x*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A300049 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A300049() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(SQ.monomial(new Q(2), 0),
      SQ.multiply(SQ.multiply(SQ.monomial(new Q(3), 0), SQ.x()), SQ.powE(a, new Q(k)))), exact(new
      Q(k)).longValueExact()));
  }
}
