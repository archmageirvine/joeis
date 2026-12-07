package irvine.oeis.a204;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A204218 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} n * (x*A(x))^(n*(n+1)/2) / (1 - x^n*A(x)^n).
 * @author Gregory Morse
 */
public class A204218 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A204218() {
    super(1, false, k -> new Q(k).multiply(new Q(k).add(new Q(1))).divide(new Q(2)), (k, a) ->
      SQ.divide(SQ.multiply(SQ.monomial(new Q(k), 0), SQ.powE(a, new Q(k).multiply(new Q(k).add(new
      Q(1))).divide(new Q(2)))), SQ.subtract(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.pow(SQ.x(), exact(new
      Q(k)).longValueExact()), SQ.powE(a, new Q(k))))));
  }
}
