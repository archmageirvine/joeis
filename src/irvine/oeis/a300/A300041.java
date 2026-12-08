package irvine.oeis.a300;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A300041 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * (1 + x*A(x)^(n-1))^n.
 * @author Gregory Morse
 */
public class A300041 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A300041() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.x(), SQ.powE(a, new
      Q(k).subtract(new Q(1))))), exact(new Q(k)).longValueExact()));
  }
}
