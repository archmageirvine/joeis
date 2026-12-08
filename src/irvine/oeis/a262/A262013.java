package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A262013 G.f. A(x) satisfies: A(x)^4 = Sum_{n&gt;=0} (4*n)!/(n!)^4 * x^n / A(x)^(4*n).
 * @author Gregory Morse
 */
public class A262013 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A262013() {
    super(4, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.monomial(new Q(Functions.FACTORIAL.z(exact(new Q(4).multiply(new
      Q(k))).longValueExact())).divide(new Q(Functions.FACTORIAL.z(exact(new
      Q(k)).longValueExact())).pow(exact(new Q(4)).longValueExact())), 0), SQ.powE(a, new Q(4).multiply(new
      Q(k)))));
  }
}
