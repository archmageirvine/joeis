package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192036 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(n*x)^n/n!.
 * @author Gregory Morse
 */
public class A192036 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192036() {
    super(1, true, k -> new Q(k), (k, a) -> SQ.divide(SQ.pow(SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k), 0),
      SQ.x())), exact(new Q(k)).longValueExact()), SQ.monomial(new Q(Functions.FACTORIAL.z(exact(new
      Q(k)).longValueExact())), 0)));
  }
}
