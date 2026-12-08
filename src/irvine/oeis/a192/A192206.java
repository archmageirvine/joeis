package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192206 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} x^n*A(x)^n/(1 - x^n*A(x)^n).
 * @author Gregory Morse
 */
public class A192206 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192206() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.powE(a, new Q(k)), SQ.subtract(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.pow(SQ.x(), exact(new Q(k)).longValueExact()), SQ.powE(a, new Q(k))))));
  }
}
