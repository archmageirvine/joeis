package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192259 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * (1 + A(x))^n * A(x)^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A192259 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192259() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), a), exact(new
      Q(k)).longValueExact()), SQ.powE(a, new Q(k).multiply(new Q(k).add(new Q(1))).divide(new Q(2)))));
  }
}
