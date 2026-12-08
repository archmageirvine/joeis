package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A296235 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n+1)^(2*n-1)/n! * x^n/A(x)^n.
 * @author Gregory Morse
 */
public class A296235 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A296235() {
    super(1, true, k -> new Q(k), (k, a) -> SQ.divide(SQ.monomial(new Q(k).add(new Q(1)).pow(exact(new Q(2).multiply(new
      Q(k)).subtract(new Q(1))).longValueExact()).divide(new Q(Functions.FACTORIAL.z(exact(new
      Q(k)).longValueExact()))), 0), SQ.powE(a, new Q(k))));
  }
}
