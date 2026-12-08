package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A219358 G.f. satisfies: A(x) = Sum_{n&gt;=0} n! * x^n * A(x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A219358 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A219358() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.monomial(new Q(Functions.FACTORIAL.z(exact(new
      Q(k)).longValueExact())), 0), SQ.powE(a, new Q(k).multiply(new Q(k).subtract(new Q(1))).divide(new Q(2)))));
  }
}
