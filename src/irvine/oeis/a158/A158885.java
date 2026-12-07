package irvine.oeis.a158;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A158885 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * A(2^n*x)^(2n/2^n).
 * @author Gregory Morse
 */
public class A158885 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A158885() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(2).pow(exact(new
      Q(k)).longValueExact()), 0), SQ.x())), new Q(2).multiply(new Q(k)).divide(new Q(2).pow(exact(new
      Q(k)).longValueExact()))));
  }
}
