package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192400 G.f. A(x) satisfies A(x) = 1 + Sum_{n&gt;=1} A(x)^n * x^(2*n-1)/(1 - x^(2*n-1)).
 * @author Gregory Morse
 */
public class A192400 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192400() {
    super(1, false, k -> Q.TWO.multiply(new Q(k)).subtract(Q.ONE), (k, a) -> SQ.divide(SQ.powE(a, new Q(k)),
      SQ.subtract(SQ.monomial(Q.ONE, 0), SQ.pow(SQ.x(), exact(Q.TWO.multiply(new Q(k)).subtract(new
      Q(1))).longValueExact()))));
  }
}
