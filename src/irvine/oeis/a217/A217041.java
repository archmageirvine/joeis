package irvine.oeis.a217;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A217041 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * (A(x)^n + 1/A(x)^n)^n.
 * @author Gregory Morse
 */
public class A217041 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A217041() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(SQ.powE(a, new Q(k)), SQ.divide(SQ.monomial(new Q(1), 0),
      SQ.powE(a, new Q(k)))), exact(new Q(k)).longValueExact()));
  }
}
