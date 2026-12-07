package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A125281 E.g.f. satisfies: A(x) = Sum{n&gt;=0} x^n * A(n*x)/n!.
 * @author Gregory Morse
 */
public class A125281 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A125281() {
    super(1, true, k -> new Q(k), (k, a) -> SQ.divide(SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k), 0), SQ.x())),
      SQ.monomial(new Q(Functions.FACTORIAL.z(exact(new Q(k)).longValueExact())), 0)));
  }
}
