package irvine.oeis.a196;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A196196 G.f.: A(x) = Sum_{n&gt;=0} x^n*(A(n*x) + A(-n*x))/2.
 * @author Gregory Morse
 */
public class A196196 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A196196() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.add(SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k), 0),
      SQ.x())), SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k).negate(), 0), SQ.x()))), SQ.monomial(new Q(2),
      0)));
  }
}
