package irvine.oeis.a209;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A209238 G.f.: A(x) = Sum_{n&gt;=0} x^n * A(n*x) / A(x)^n.
 * @author Gregory Morse
 */
public class A209238 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A209238() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k), 0), SQ.x())),
      SQ.powE(a, new Q(k))));
  }
}
