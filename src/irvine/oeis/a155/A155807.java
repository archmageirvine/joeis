package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A155807 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} x^n/n! * A(x)^(n(n+1)).
 * @author Gregory Morse
 */
public class A155807 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A155807() {
    super(1, true, k -> new Q(k), (k, a) -> SQ.multiply(SQ.monomial(new Q(1).divide(new Q(Functions.FACTORIAL.z(exact(new
      Q(k)).longValueExact()))), 0), SQ.powE(a, new Q(k).multiply(new Q(k).add(new Q(1))))));
  }
}
