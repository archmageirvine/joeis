package irvine.oeis.a199;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A199410 G.f. satisfies: A(x) = Sum_{n&gt;=0} A(x)^n * x^(n*(n+1)/2) * (1 - x^(n+1))/(1 - x).
 * @author Gregory Morse
 */
public class A199410 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A199410() {
    super(1, false, k -> new Q(k).multiply(new Q(k).add(new Q(1))).divide(new Q(2)), (k, a) ->
      SQ.divide(SQ.multiply(SQ.powE(a, new Q(k)), SQ.subtract(SQ.monomial(new Q(1), 0), SQ.pow(SQ.x(), exact(new
      Q(k).add(new Q(1))).longValueExact()))), SQ.subtract(SQ.monomial(new Q(1), 0), SQ.x())));
  }
}
