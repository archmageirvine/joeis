package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192403 G.f. A(x) satisfies A(x) = 1 + Sum_{n&gt;=1} A(x)^n * 2*x^n/(1 - 2*x^(2*n)).
 * @author Gregory Morse
 */
public class A192403 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192403() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.multiply(SQ.powE(a, new Q(k)), SQ.monomial(new Q(2), 0)),
      SQ.subtract(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.monomial(new Q(2), 0), SQ.pow(SQ.x(), exact(new
      Q(2).multiply(new Q(k))).longValueExact())))));
  }
}
