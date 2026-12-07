package irvine.oeis.a158;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A158889 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} x^n * A(n^2*x)^(1/n).
 * @author Gregory Morse
 */
public class A158889 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A158889() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k).pow(exact(new
      Q(2)).longValueExact()), 0), SQ.x())), new Q(1).divide(new Q(k))));
  }
}
