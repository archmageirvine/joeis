package irvine.oeis.a298;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A298694 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} binomial( n*(n+1), n)/(n+1) * x^n / A(x)^(n^2).
 * @author Gregory Morse
 */
public class A298694 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A298694() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.monomial(new Q(Binomial.binomial(exact(new Q(k).multiply(new
      Q(k).add(new Q(1)))).longValueExact(), exact(new Q(k)).longValueExact())).divide(new Q(k).add(new Q(1))),
      0), SQ.powE(a, new Q(k).pow(exact(new Q(2)).longValueExact()))));
  }
}
