package irvine.oeis.a218;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A218294 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} 2*x^n * A(x)^(2*n^2).
 * @author Gregory Morse
 */
public class A218294 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A218294() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.monomial(new Q(2), 0), SQ.powE(a, new Q(2).multiply(new
      Q(k).pow(exact(new Q(2)).longValueExact())))));
  }
}
