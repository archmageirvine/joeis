package irvine.oeis.a158;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A158888 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * A(2^n*x)^n.
 * @author Gregory Morse
 */
public class A158888 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A158888() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(2).pow(exact(new
      Q(k)).longValueExact()), 0), SQ.x())), exact(new Q(k)).longValueExact()));
  }
}
