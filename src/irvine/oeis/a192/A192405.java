package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192405 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} x^(n+1) * A(x)^n/(1 - x*A(x)^(2*n)).
 * @author Gregory Morse
 */
public class A192405 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192405() {
    super(1, false, k -> new Q(k).add(Q.ONE), (k, a) -> SQ.divide(SQ.powE(a, new Q(k)), SQ.subtract(SQ.monomial(new
      Q(1), 0), SQ.multiply(SQ.x(), SQ.powE(a, Q.TWO.multiply(new Q(k)))))));
  }
}
