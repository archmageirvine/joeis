package irvine.oeis.a307;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A307398 G.f. A(x) satisfies: A(x) = 1 + Sum_{k&gt;=1} k*x^k*A(x)^k/(1 - x^k).
 * @author Gregory Morse
 */
public class A307398 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A307398() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.multiply(SQ.monomial(new Q(k), 0), SQ.powE(a, new Q(k))),
      SQ.subtract(SQ.monomial(new Q(1), 0), SQ.pow(SQ.x(), exact(new Q(k)).longValueExact()))));
  }
}
