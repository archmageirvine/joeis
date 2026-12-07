package irvine.oeis.a298;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A298693 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} binomial( n*(n+1), n)/(n+1) * x^n / A(x)^( n*(n+1) ).
 * @author Gregory Morse
 */
public class A298693 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A298693() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.monomial(new Q(Binomial.binomial(exact(new Q(k).multiply(new
      Q(k).add(new Q(1)))).longValueExact(), exact(new Q(k)).longValueExact())).divide(new Q(k).add(new Q(1))),
      0), SQ.powE(a, new Q(k).multiply(new Q(k).add(new Q(1))))));
  }
}
