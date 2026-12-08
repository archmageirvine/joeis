package irvine.oeis.a380;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A380687 G.f. satisfies A(x) = Sum_{n&gt;=0} x^n * (1+x)^(2*n^2) / A(x)^(n*(n+1)).
 * @author Gregory Morse
 */
public class A380687 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A380687() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.x()), exact(new
      Q(2).multiply(new Q(k).pow(exact(new Q(2)).longValueExact()))).longValueExact()), SQ.powE(a, new
      Q(k).multiply(new Q(k).add(new Q(1))))));
  }
}
