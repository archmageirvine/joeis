package irvine.oeis.a300;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A300043 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * A(x)^n * (1 + x*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A300043 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A300043() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.powE(a, new Q(k)), SQ.pow(SQ.add(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.x(), SQ.powE(a, new Q(k)))), exact(new Q(k)).longValueExact())));
  }
}
