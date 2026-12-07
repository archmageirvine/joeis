package irvine.oeis.a210;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A210525 G.f.: A(x) = Sum_{n&gt;=0} x^n * A(n*x) * A(-n*x).
 * @author Gregory Morse
 */
public class A210525 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A210525() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k), 0), SQ.x())),
      SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k).negate(), 0), SQ.x()))));
  }
}
