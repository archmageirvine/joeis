package irvine.oeis.a198;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A198916 G.f. satisfies: A(x) = Sum_{n&gt;=0} n!*x^n*A(x)^(2*n).
 * @author Gregory Morse
 */
public class A198916 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A198916() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.monomial(new Q(Functions.FACTORIAL.z(exact(new
      Q(k)).longValueExact())), 0), SQ.powE(a, new Q(2).multiply(new Q(k)))));
  }
}
