package irvine.oeis.a194;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A194691 G.f. A(x) satisfies A(x) = 1 + Sum_{n&gt;=1} A(x)^n * x^n*(1 + x^n)^n.
 * @author Gregory Morse
 */
public class A194691 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A194691() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.powE(a, new Q(k)), SQ.pow(SQ.add(SQ.monomial(new Q(1), 0),
      SQ.pow(SQ.x(), exact(new Q(k)).longValueExact())), exact(new Q(k)).longValueExact())));
  }
}
