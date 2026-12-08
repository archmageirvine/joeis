package irvine.oeis.a298;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A298689 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} binomial( n^2, n) * x^n / A(x)^( n^2 ).
 * @author Gregory Morse
 */
public class A298689 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A298689() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.monomial(new Q(Binomial.binomial(exact(new Q(k).pow(exact(new
      Q(2)).longValueExact())).longValueExact(), exact(new Q(k)).longValueExact())), 0), SQ.powE(a, new
      Q(k).pow(exact(new Q(2)).longValueExact()))));
  }
}
