package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192402 G.f. A(x) satisfies A(x) = 1 + Sum_{n&gt;=1} A(x)^n * 2*x^(2*n-1)/(1 - 2*x^(2*n-1)).
 * @author Gregory Morse
 */
public class A192402 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192402() {
    super(1, false, k -> Q.TWO.multiply(new Q(k)).subtract(Q.ONE), (k, a) -> SQ.divide(SQ.multiply(SQ.powE(a, new
      Q(k)), SQ.monomial(Q.TWO, 0)), SQ.subtract(SQ.monomial(Q.ONE, 0), SQ.multiply(SQ.monomial(Q.TWO,
      0), SQ.pow(SQ.x(), exact(Q.TWO.multiply(new Q(k)).subtract(Q.ONE)).longValueExact())))));
  }
}
