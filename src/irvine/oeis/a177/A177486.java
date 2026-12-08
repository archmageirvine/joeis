package irvine.oeis.a177;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A177486 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^(n(n+1)/2) * (1 + x*A(x))^n.
 * @author Gregory Morse
 */
public class A177486 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A177486() {
    super(1, false, k -> new Q(k).multiply(new Q(k).add(new Q(1))).divide(new Q(2)), (k, a) ->
      SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.x(), a)), exact(new Q(k)).longValueExact()));
  }
}
