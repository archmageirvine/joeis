package irvine.oeis.a380;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A380679 G.f. A(x) satisfies A(x) = Sum_{n&gt;=0} x^n * (1+x)^(n*(3*n+1)/2) / A(x)^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A380679 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A380679() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.x()), exact(new
      Q(k).multiply(new Q(3).multiply(new Q(k)).add(new Q(1))).divide(new Q(2))).longValueExact()), SQ.powE(a,
      new Q(k).multiply(new Q(k).add(new Q(1))).divide(new Q(2)))));
  }
}
