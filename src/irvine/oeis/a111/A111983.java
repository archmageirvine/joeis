package irvine.oeis.a111;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A111983 G.f.: A(x) = Sum_{n&gt;=0} (2*n+1) * 8^n * x^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A111983 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A111983() {
    super(1, false, k -> new Q(k).multiply(new Q(k).add(new Q(1))).divide(new Q(2)), (k, a) -> SQ.monomial(new
      Q(2).multiply(new Q(k)).add(new Q(1)).multiply(new Q(8).pow(exact(new Q(k)).longValueExact())), 0));
  }
}
