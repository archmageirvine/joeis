package irvine.oeis.a307;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A307396 G.f. A(x) satisfies: A(x) = 1 + Sum_{k&gt;=1} x^k*A(x)^k/(1 + x^k).
 * @author Gregory Morse
 */
public class A307396 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A307396() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.powE(a, new Q(k)), SQ.add(SQ.monomial(new Q(1), 0),
      SQ.pow(SQ.x(), exact(new Q(k)).longValueExact()))));
  }
}
