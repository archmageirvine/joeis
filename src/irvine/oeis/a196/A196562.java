package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A196562 E.g.f. satisfies: A(x) = 1 + Sum{n&gt;=1} x^n * A(n^2*x)^(1/n) / n!.
 * @author Gregory Morse
 */
public class A196562 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A196562() {
    super(1, true, k -> new Q(k), (k, a) -> SQ.divide(SQ.powE(SQ.substitute(a, SQ.multiply(SQ.monomial(new
      Q(k).pow(exact(new Q(2)).longValueExact()), 0), SQ.x())), new Q(1).divide(new Q(k))), SQ.monomial(new
      Q(Functions.FACTORIAL.z(exact(new Q(k)).longValueExact())), 0)));
  }
}
