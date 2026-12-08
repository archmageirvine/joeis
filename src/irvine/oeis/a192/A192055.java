package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192055 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} A(2^n*x)^n * x^n/n!.
 * @author Gregory Morse
 */
public class A192055 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192055() {
    super(1, true, k -> new Q(k), (k, a) -> SQ.divide(SQ.pow(SQ.substitute(a, SQ.multiply(SQ.monomial(new
      Q(2).pow(exact(new Q(k)).longValueExact()), 0), SQ.x())), exact(new Q(k)).longValueExact()),
      SQ.monomial(new Q(Functions.FACTORIAL.z(exact(new Q(k)).longValueExact())), 0)));
  }
}
