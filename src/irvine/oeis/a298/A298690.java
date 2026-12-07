package irvine.oeis.a298;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A298690 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} binomial( n*(n+1)/2, n) * x^n / A(x)^( n*(n+1)/2 ).
 * @author Gregory Morse
 */
public class A298690 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A298690() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.monomial(new Q(Binomial.binomial(exact(new Q(k).multiply(new
      Q(k).add(new Q(1))).divide(new Q(2))).longValueExact(), exact(new Q(k)).longValueExact())), 0), SQ.powE(a,
      new Q(k).multiply(new Q(k).add(new Q(1))).divide(new Q(2)))));
  }
}
